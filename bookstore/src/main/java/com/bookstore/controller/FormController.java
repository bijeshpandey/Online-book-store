package com.bookstore.controller;

import com.bookstore.dto.BookRequest;
import com.bookstore.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class FormController {
    private final CartService cartService;
    private final OrderService orderService;
    private final BookService bookService;

    @PostMapping("/cart/add")
    public String addToCart(@AuthenticationPrincipal UserDetails user,
                            @RequestParam Long bookId,
                            @RequestParam(defaultValue = "1") int quantity) {
        cartService.addToCart(user.getUsername(), bookId, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/cart/remove/{id}")
    public String remove(@AuthenticationPrincipal UserDetails user, @PathVariable Long id) {
        cartService.removeItem(user.getUsername(), id);
        return "redirect:/cart";
    }

    @PostMapping("/checkout")
    public String checkout(@AuthenticationPrincipal UserDetails user) {
        orderService.placeOrder(user.getUsername());
        return "redirect:/orders";
    }

    @PostMapping("/admin/books")
    @PreAuthorize("hasRole('ADMIN')")
    public String createBook(@Valid @ModelAttribute("bookForm") BookRequest req) {
        bookService.create(req);
        return "redirect:/admin/books";
    }

    @PostMapping("/admin/books/{id}/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/admin/books";
    }
}
