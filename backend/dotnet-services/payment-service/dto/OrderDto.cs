public class OrderDto
{
    public int id { get; set; }
    public int userId { get; set; }
    public string status { get; set; }
    public decimal totalAmount { get; set; }
    public DateTime orderDate { get; set; }
    public List<OrderItemDto> orderItems { get; set; }
}

public class OrderItemDto
{
    public int id { get; set; }
    public int productId { get; set; }
    public int quantity { get; set; }
    public decimal price { get; set; }
}