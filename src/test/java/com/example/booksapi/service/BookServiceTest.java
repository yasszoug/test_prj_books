package com.example.booksapi.service;

import com.example.booksapi.model.Author;
import com.example.booksapi.model.Book;
import com.example.booksapi.store.InMemoryStore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class BookServiceTest {

    private BookService service;
    private InMemoryStore store;

    @BeforeEach
    void setup() {
        store = mock(InMemoryStore.class);
        service = new BookService(store);
    }

    @Test
    void testAddBook() {
        Book book = new Book("1", "Java 17", "John Doe",
                LocalDate.of(2021, 1, 1), "Tech");

        service.addBook(book);

        ArgumentCaptor<Book> captor = ArgumentCaptor.forClass(Book.class);
        verify(store).saveBook(captor.capture());
        assertThat(captor.getValue().getTitle()).isEqualTo("Java 17");
    }

    @Test
    void testGetById() {
        Book book = new Book(1L, "Java 17", "John Doe", LocalDate.now(), "Tech");
        when(store.getBookById("1")).thenReturn(Optional.of(book));

        Optional<Book> result = service.getById("1");

        assertThat(result).isPresent();
        assertThat(result.get().getAuthor()).isEqualTo("John Doe");
    }

    @Test
    void testDelete() {
        service.deleteBook(1L);
        verify(store).deleteBook(1L);
    }

    @Test
    void testRatingAlgorithm() {
        Book book = new Book(1L, "Java 17", "Good Author",
                LocalDate.now().minusYears(1), "Tech");

        double rating = service.computeRating(book);

        assertThat(rating).isBetween(0.0, 10.0);
    }

    @Test
    void testGetAuthorsFromBookIds() {
        Book b1 = new Book(1L, "Book A", "Author X", LocalDate.now(), "Type");
        Book b2 = new Book(2L, "Book B", "Author X", LocalDate.now(), "Type");
        Book b3 = new Book(3L, "Book C", "Author Y", LocalDate.now(), "Type");

        when(store.getBookById(1L)).thenReturn(Optional.of(b1));
        when(store.getBookById("2")).thenReturn(Optional.of(b2));
        when(store.getBookById("3")).thenReturn(Optional.of(b3));

        var authors = service.getUniqueAuthorsFromBooks(
                java.util.List.of("1", "2", "3")
        );

        assertThat(Optional.ofNullable(authors)).containsExactlyInAnyOrder("Author X", "Author Y");
    }
}
