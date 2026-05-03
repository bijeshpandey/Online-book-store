package com.bookstore.service;

import com.bookstore.dto.BookRequest;
import com.bookstore.entity.Book;
import com.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public List<Book> findAll() { return bookRepository.findAll(); }
    public Book findById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
    }
    public List<Book> search(String q) {
        if (q == null || q.isBlank()) return findAll();
        return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(q, q);
    }
    public Book create(BookRequest r) {
        return bookRepository.save(Book.builder()
                .title(r.getTitle()).author(r.getAuthor())
                .description(r.getDescription()).price(r.getPrice())
                .stock(r.getStock()).imageUrl(r.getImageUrl()).build());
    }
    public Book update(Long id, BookRequest r) {
        Book b = findById(id);
        b.setTitle(r.getTitle()); b.setAuthor(r.getAuthor());
        b.setDescription(r.getDescription()); b.setPrice(r.getPrice());
        b.setStock(r.getStock()); b.setImageUrl(r.getImageUrl());
        return bookRepository.save(b);
    }
    public void delete(Long id) { bookRepository.deleteById(id); }
}
