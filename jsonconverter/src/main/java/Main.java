import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer(1, "Anna Kowalska");

        OrderItem orderItem = new OrderItem(501, "Klawiatura", 1);

        Order order = new Order(1001, "SHIPPED", "149.99", customer, List.of(orderItem));

        ObjectMapper mapper = new ObjectMapper();

        try {
            String json = mapper.writeValueAsString(List.of(order));

//            System.out.println(json);

            List<Order> orders = mapper.readValue(json, new TypeReference<>() {
            });

//            System.out.println(orders);

//            orders.stream()
//                    .flatMap(order1 -> order1.items().stream())
//                    .map(OrderItem::name)
//                    .forEach(System.out::println);

            String json2 = """
                    {
                        "id": 1001,
                        "status": "SHIPPED",
                        "total_amount": "149.99",
                        "customer": {
                          "id": 1,
                          "name": "Anna Kowalska"
                        },
                        "items": [
                          {
                            "product_id": 501,
                            "name": "Klawiatura",
                            "quantity": 1
                          }
                        ]
                      }""";
            Order order2 = mapper.readValue(json2, Order.class);
            System.out.println(order2);

        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
