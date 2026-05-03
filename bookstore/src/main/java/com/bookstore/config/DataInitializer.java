package com.bookstore.config;

import com.bookstore.entity.*;
import com.bookstore.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByUsername("admin")) {
            userRepository.save(User.builder()
                    .username("admin").email("admin@bookstore.com")
                    .password(passwordEncoder.encode("admin123"))
                    .roles(Set.of(Role.ADMIN)).build());
            userRepository.save(User.builder()
                    .username("user").email("user@bookstore.com")
                    .password(passwordEncoder.encode("user123"))
                    .roles(Set.of(Role.CUSTOMER)).build());
        }
        if (bookRepository.count() == 0) {
            bookRepository.save(Book.builder().title("Clean Code").author("Robert C. Martin")
                    .description("A handbook of agile software craftsmanship.")
                    .price(new BigDecimal("450.00")).stock(20)
                    .imageUrl("https://m.media-amazon.com/images/I/41xShlnTZTL._SX374_BO1,204,203,200_.jpg").build());
            bookRepository.save(Book.builder().title("Effective Java").author("Joshua Bloch")
                    .description("Best practices for the Java platform.")
                    .price(new BigDecimal("550.00")).stock(15)
                    .imageUrl("https://m.media-amazon.com/images/I/51T1Xigw9NL.jpg").build());
            bookRepository.save(Book.builder().title("Spring in Action").author("Craig Walls")
                    .description("Covers Spring Boot, Spring Cloud and reactive programming.")
                    .price(new BigDecimal("650.00")).stock(10)
                    .imageUrl("https://m.media-amazon.com/images/I/51tFv5JqxlL.jpg").build());
            bookRepository.save(Book.builder().title("Java: The Complete Reference").author("Herbert Schildt")
                    .description("Comprehensive guide to Java SE.")
                    .price(new BigDecimal("750.00")).stock(8)
                    .imageUrl("https://m.media-amazon.com/images/I/51JYHM5CmOL.jpg").build());
        }
    }
}
