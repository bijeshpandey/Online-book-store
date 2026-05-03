package com.bookstore.controller;

import com.bookstore.entity.Order;
import com.bookstore.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderRestController {
    private final OrderService orderService;

    @PostMapping("/checkout")
    public Order checkout(@AuthenticationPrincipal UserDetails user) {
        return orderService.placeOrder(user.getUsername());
    }

    @GetMapping("/me")
    public List<Order> myOrders(@AuthenticationPrincipal UserDetails user) {
        return orderService.myOrders(user.getUsername());
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<Order> all() { return orderService.allOrders(); }
}
