import com.fasterxml.jackson.annotation.JsonProperty;


import java.util.List;

public record Order(
    int id,
    String status,
    @JsonProperty("total_amount")
    String totalAmount,
    Customer customer,
    List <OrderItem> items
){}
