package com.bookstore.service;

import com.bookstore.entity.*;
import com.bookstore.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartItemRepository cartItemRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public List<CartItem> getCart(String username) {
        User u = userRepository.findByUsername(username).orElseThrow();
        return cartItemRepository.findByUser(u);
    }

    public BigDecimal total(String username) {
        return getCart(username).stream()
                .map(c -> c.getBook().getPrice().multiply(BigDecimal.valueOf(c.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Transactional
    public CartItem addToCart(String username, Long bookId, int qty) {
        User u = userRepository.findByUsername(username).orElseThrow();
        Book b = bookRepository.findById(bookId).orElseThrow();
        CartItem item = cartItemRepository.findByUserIdAndBookId(u.getId(), bookId)
                .orElseGet(() -> CartItem.builder().user(u).book(b).quantity(0).build());
        item.setQuantity(item.getQuantity() + qty);
        return cartItemRepository.save(item);
    }

    @Transactional
    public void removeItem(String username, Long itemId) {
        User u = userRepository.findByUsername(username).orElseThrow();
        CartItem item = cartItemRepository.findById(itemId).orElseThrow();
        if (!item.getUser().getId().equals(u.getId())) throw new RuntimeException("Forbidden");
        cartItemRepository.delete(item);
    }

    @Transactional
    public void clear(String username) {
        User u = userRepository.findByUsername(username).orElseThrow();
        cartItemRepository.deleteByUser(u);
    }
}
