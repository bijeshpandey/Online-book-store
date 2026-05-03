package com.bookstore.controller;

import com.bookstore.dto.BookRequest;
import com.bookstore.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class ViewController {
    private final BookService bookService;
    private final CartService cartService;
    private final OrderService orderService;

    @GetMapping("/")
    public String home(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("books", bookService.search(q));
        model.addAttribute("q", q);
        return "home";
    }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/register")
    public String register() { return "register"; }

    @GetMapping("/books/{id}")
    public String bookDetail(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.findById(id));
        return "book-detail";
    }

    @GetMapping("/cart")
    public String cart(@AuthenticationPrincipal UserDetails user, Model model) {
        model.addAttribute("items", cartService.getCart(user.getUsername()));
        model.addAttribute("total", cartService.total(user.getUsername()));
        return "cart";
    }

    @GetMapping("/orders")
    public String orders(@AuthenticationPrincipal UserDetails user, Model model) {
        model.addAttribute("orders", orderService.myOrders(user.getUsername()));
        return "orders";
    }

    @GetMapping("/admin/books")
    public String adminBooks(Model model) {
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("bookForm", new BookRequest());
        return "admin-books";
    }

    @GetMapping("/admin/orders")
    public String adminOrders(Model model) {
        model.addAttribute("orders", orderService.allOrders());
        return "admin-orders";
    }
}
