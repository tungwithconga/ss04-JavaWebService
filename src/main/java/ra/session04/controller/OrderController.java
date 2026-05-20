package ra.session04.controller;

import org.springframework.web.bind.annotation.*;
import ra.session04.model.Order;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @PostMapping
    public Order createOrder(@RequestBody Order order) {

        order.setOrderId(UUID.randomUUID().toString());

        return order;
    }
}