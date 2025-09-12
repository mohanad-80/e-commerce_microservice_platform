using Microsoft.AspNetCore.Mvc;
using Microsoft.EntityFrameworkCore;
using System.Threading.Tasks;
using System.Collections.Generic;
using System.Net.Http;
using System.Net.Http.Json;

[ApiController]
[Route("api/[controller]")]
public class PaymentController : ControllerBase
{
    private readonly PaymentDbContext _context;
    private readonly IHttpClientFactory _httpClientFactory;

    public PaymentController(PaymentDbContext context, IHttpClientFactory httpClientFactory)
    {
        _context = context;
        _httpClientFactory = httpClientFactory;
    }

    [HttpPost]
    public async Task<IActionResult> CreatePayment([FromBody] PaymentDto paymentDto)
    {
        var client = _httpClientFactory.CreateClient("OrderService");

        var orderResponse = await client.GetAsync($"{paymentDto.orderId}");
        if (!orderResponse.IsSuccessStatusCode)
            return BadRequest("Order not found in order service.");

        var order = await orderResponse.Content.ReadFromJsonAsync<OrderDto>();
        if (order == null)
            return BadRequest("Order not found or invalid response.");

        if (order.userId != paymentDto.userId)
            return BadRequest("User ID does not match the order's user.");

        var payment = new Payment
        {
            OrderId = paymentDto.orderId,
            UserId = paymentDto.userId,
            Status = "PAID",
            PaymentDate = DateTime.UtcNow,
            Amount = order.totalAmount
        };

        _context.Payments.Add(payment);
        await _context.SaveChangesAsync();

        var patchResponse = await client.PatchAsync($"{paymentDto.orderId}/status?status=PAID", null);

        if (!patchResponse.IsSuccessStatusCode)
            return StatusCode(500, "Payment created, but failed to update order status.");

        return CreatedAtAction(nameof(GetPaymentById), new { id = payment.id }, payment);
    }

    [HttpGet]
    public async Task<ActionResult<IEnumerable<Payment>>> GetAllPayments()
    {
        return await _context.Payments.ToListAsync();
    }

    [HttpGet("{id}")]
    public async Task<ActionResult<Payment>> GetPaymentById(int id)
    {
        var payment = await _context.Payments.FindAsync(id);
        if (payment == null)
            return NotFound();
        return payment;
    }
}