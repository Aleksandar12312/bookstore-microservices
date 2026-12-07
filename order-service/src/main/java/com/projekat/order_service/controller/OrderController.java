package com.projekat.order_service.controller;

import com.projekat.order_service.model.Order;
import com.projekat.order_service.model.Status;
import com.projekat.order_service.service.OrderService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/create/{userId}")
    @RateLimiter(name = "createOrder", fallbackMethod = "createOrderFallback")
    public ResponseEntity<Order> createOrder(@PathVariable Integer userId) {

        Order order = orderService.createOrder(userId);

        return ResponseEntity.status(201).body(order);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Integer id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable Integer id,
                                             @RequestBody Order order) {
        return ResponseEntity.ok(orderService.updateOrder(id, order));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Integer id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(@PathVariable Integer id,
                                              @RequestParam Status status) {
        return ResponseEntity.ok(orderService.updateStatus(id, status));
    }



    public ResponseEntity<Order> createOrderFallback(Exception exception){
        return new ResponseEntity<>(HttpStatus.TOO_MANY_REQUESTS);
    }
}
