using Microsoft.AspNetCore.Http;
using Microsoft.AspNetCore.Mvc;
using StackExchange.Redis;

namespace cart_service.Controllers;

[Route("api/[controller]")]
[ApiController]
public class CartController : ControllerBase
{
    private readonly IDatabase _redisDb;
    private readonly IHttpClientFactory _httpClientFactory;

    public CartController(IConnectionMultiplexer redis, IHttpClientFactory httpClientFactory)
    {
        _redisDb = redis.GetDatabase();
        _httpClientFactory = httpClientFactory;
    }

    [HttpPost]
    public async Task<IActionResult> AddToCart(string userId, string productId, int quantity)
    {
        // Call product service to check stock
        var client = _httpClientFactory.CreateClient("ProductService");
        var response = await client.GetAsync($"{productId}/has-stock?quantity={quantity}");
        if (!response.IsSuccessStatusCode)
            return BadRequest("Could not verify product stock.");

        var hasStock = bool.Parse(await response.Content.ReadAsStringAsync());
        if (!hasStock)
            return BadRequest("Not enough stock for this product.");

        string cartKey = $"cart:{userId}";
        await _redisDb.HashSetAsync(cartKey, productId, quantity);
        await _redisDb.KeyExpireAsync(cartKey, TimeSpan.FromHours(24));
        return Ok("Added to cart");
    }

    [HttpGet]
    public async Task<IActionResult> GetCart(string userId)
    {
        string cartKey = $"cart:{userId}";
        var items = await _redisDb.HashGetAllAsync(cartKey);
        return Ok(items.ToDictionary(
            x => x.Name.ToString(),
            x => (int)x.Value
        ));
    }

    [HttpDelete]
    public async Task<IActionResult> RemoveFromCart(string userId, string productId)
    {
        string cartKey = $"cart:{userId}";
        await _redisDb.HashDeleteAsync(cartKey, productId);
        return Ok("Removed from cart");
    }

    [HttpPost("expire")]
    public async Task<IActionResult> SetCartExpiration(string userId, int? hours)
    {
        string cartKey = $"cart:{userId}";
        bool exists = await _redisDb.KeyExistsAsync(cartKey);
        if (!exists)
            return NotFound("Cart not found.");

        if (hours == null || hours <= 0)
        {
            await _redisDb.KeyPersistAsync(cartKey);
            return Ok("Cart set to never expire.");
        }
        else
        {
            await _redisDb.KeyExpireAsync(cartKey, TimeSpan.FromHours(hours.Value));
            return Ok($"Cart expiration set to {hours} hours.");
        }
    }
}

