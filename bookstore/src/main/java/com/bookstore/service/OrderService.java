package com.bookstore.service;

import com.bookstore.entity.*;
import com.bookstore.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    @Transactional
    public Order placeOrder(String username) {
        User u = userRepository.findByUsername(username).orElseThrow();
        List<CartItem> cart = cartItemRepository.findByUser(u);
        if (cart.isEmpty()) throw new RuntimeException("Cart is empty");

        Order order = Order.builder()
                .user(u).orderDate(LocalDateTime.now())
                .status("PLACED").totalAmount(BigDecimal.ZERO).build();

        BigDecimal total = BigDecimal.ZERO;
        for (CartItem c : cart) {
            Book b = c.getBook();
            if (b.getStock() < c.getQuantity())
                throw new RuntimeException("Out of stock: " + b.getTitle());
            b.setStock(b.getStock() - c.getQuantity());
            bookRepository.save(b);

            OrderItem oi = OrderItem.builder()
                    .order(order).book(b).quantity(c.getQuantity())
                    .price(b.getPrice()).build();
            order.getItems().add(oi);
            total = total.add(b.getPrice().multiply(BigDecimal.valueOf(c.getQuantity())));
        }
        order.setTotalAmount(total);
        Order saved = orderRepository.save(order);
        cartItemRepository.deleteByUser(u);
        return saved;
    }

    public List<Order> myOrders(String username) {
        User u = userRepository.findByUsername(username).orElseThrow();
        return orderRepository.findByUserOrderByOrderDateDesc(u);
    }

    public List<Order> allOrders() { return orderRepository.findAllByOrderByOrderDateDesc(); }
}
