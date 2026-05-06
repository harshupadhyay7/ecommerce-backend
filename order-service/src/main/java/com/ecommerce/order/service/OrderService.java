package com.ecommerce.order.service;

import com.ecommerce.order.model.Order;
import com.ecommerce.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${product.service.url}")
    private String productServiceUrl;

    public Order placeOrder(Long userId, Long productId, int quantity) {
        String productUrl = productServiceUrl + "/api/products/" + productId;
        Map<?, ?> product = restTemplate.getForObject(productUrl, Map.class);

        if (product == null) throw new RuntimeException("Product not found");

        double price = Double.parseDouble(product.get("price").toString());

        String reduceUrl = productServiceUrl + "/api/products/" + productId + "/reduce-stock?quantity=" + quantity;
        Map<?, ?> stockResponse = restTemplate.exchange(
                reduceUrl,
                org.springframework.http.HttpMethod.PUT,
                null,
                Map.class
        ).getBody();

        if (stockResponse == null || stockResponse.containsKey("error")) {
            throw new RuntimeException("Insufficient stock");
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setProductId(productId);
        order.setQuantity(quantity);
        order.setTotalPrice(price * quantity);

        return orderRepository.save(order);
    }

    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}
