package com.example.orders;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import java.util.ArrayList;
import java.util.List;
@RestController
public class OrdersController {
    // Orders Service owns order data.
    private final List<String> orders = new ArrayList<>();
    private final RestaurantClient restaurantClient;
    public OrdersController(RestaurantClient restaurantClient) {
        this.restaurantClient = restaurantClient;
    }
    @PostMapping("/orders")
    public String order(@RequestParam String customer, @RequestParam String item) {
        try {
            Double price = restaurantClient.getPrice(item);
            orders.add(customer + ":" + item);
            return "Order for " + item + " costs " + price + " EGP";
        } catch (HttpClientErrorException.NotFound e) {
            return "Error: not on the menu";
        } catch (HttpClientErrorException e) {
            return "Error: could not get menu price";
        }
    }
}
