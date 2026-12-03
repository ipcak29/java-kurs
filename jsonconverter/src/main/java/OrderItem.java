import com.fasterxml.jackson.annotation.JsonProperty;

public record OrderItem(
        @JsonProperty("product_id")
        int productId,
        String name,
        int quantity) {
}
