package com.bookstore.controller;

import com.bookstore.entity.CartItem;
import com.bookstore.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartRestController {
    private final CartService cartService;

    @GetMapping
    public List<CartItem> get(@AuthenticationPrincipal UserDetails user) {
        return cartService.getCart(user.getUsername());
    }

    @PostMapping("/add")
    public CartItem add(@AuthenticationPrincipal UserDetails user,
                        @RequestParam Long bookId,
                        @RequestParam(defaultValue = "1") int quantity) {
        return cartService.addToCart(user.getUsername(), bookId, quantity);
    }

    @DeleteMapping("/{itemId}")
    public void remove(@AuthenticationPrincipal UserDetails user, @PathVariable Long itemId) {
        cartService.removeItem(user.getUsername(), itemId);
    }
}
