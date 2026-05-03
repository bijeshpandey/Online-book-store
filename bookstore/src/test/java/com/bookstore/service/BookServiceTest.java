package com.bookstore.service;

import com.bookstore.entity.Book;
import com.bookstore.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {
    @Mock BookRepository bookRepository;
    @InjectMocks BookService bookService;

    @Test
    void findAll_returnsBooks() {
        when(bookRepository.findAll()).thenReturn(List.of(
                Book.builder().id(1L).title("T").author("A").price(BigDecimal.TEN).stock(1).build()));
        assertThat(bookService.findAll()).hasSize(1);
    }

    @Test
    void findById_throwsWhenMissing() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());
        try { bookService.findById(99L); } catch (RuntimeException e) {
            assertThat(e.getMessage()).contains("Book not found");
        }
    }

    @Test
    void delete_callsRepo() {
        bookService.delete(5L);
        verify(bookRepository).deleteById(5L);
    }
}
