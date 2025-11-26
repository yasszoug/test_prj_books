package com.example.booksapi.service;

import com.example.booksapi.model.Author;
import com.example.booksapi.model.Book;
import com.example.booksapi.store.InMemoryStore;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookService {
    private final InMemoryStore store;
    private final RestTemplate rest = new RestTemplate();

    public BookService(InMemoryStore store) {
        this.store = store;
    }

    public Book createBook(Book b) {
        return store.saveBook(b);
    }

    public Book updateBook(Long id, Book b) {
        b.setId(id);
        return store.saveBook(b);
    }

    public void deleteBook(Long id) { store.deleteBook(id); }

    public Book getById(Long id) { return store.findBook(id).orElse(null); }

    public List<Book> searchByTitle(String title) { return store.findByTitleContains(title); }

    public double computeRating(Book b) {
        if (b == null || b.getPublicationDate() == null) return 0.0;
        LocalDate today = LocalDate.now();
        double years = ChronoUnit.DAYS.between(b.getPublicationDate(), today) / 365.25;
        double recency = Math.max(0.0, 1.0 - (years / 10.0));
        double authorScore = favoredAuthorScore(b.getAuthor());
        double rating = 6.0 * recency + 4.0 * authorScore;
        rating = Math.max(0.0, Math.min(10.0, rating));
        return Math.round(rating * 100.0) / 100.0;
    }

    private double favoredAuthorScore(String author) {
        if (author == null) return 0.5;
        return switch (author) {
            case "Victor Hugo" -> 1.0;
            case "George Orwell" -> 0.9;
            case "Jane Austen" -> 0.85;
            default -> 0.5;
        };
    }

    public List<Author> authorsFromBookIds(List<Long> ids) { return store.authorsFromBookIds(ids); }

    public Object callExternal(String url) {
        ResponseEntity<Object> resp = rest.getForEntity(url, Object.class);
        return resp.getBody();
    }
}
