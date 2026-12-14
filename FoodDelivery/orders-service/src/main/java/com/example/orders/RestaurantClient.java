package com.example.orders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
@Component
public class RestaurantClient {
    private final RestTemplate restTemplate;
    public RestaurantClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    public Double getPrice(String item) {
        String url = UriComponentsBuilder
            .fromHttpUrl("http://localhost:8081/menu/price")
            .queryParam("item", item)
            .toUriString();
        return restTemplate.getForObject(url, Double.class);
    }
}
