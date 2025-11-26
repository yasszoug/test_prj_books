package com.example.booksapi.controller;

import com.example.booksapi.model.Author;
import com.example.booksapi.model.Book;
import com.example.booksapi.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BookController {
    private final BookService service;

    public BookController(BookService service) { this.service = service; }

    @PostMapping("/books")
    public ResponseEntity<Book> createBook(@Validated @RequestBody Book payload) {
        Book b = service.createBook(payload);
        return new ResponseEntity<>(b, HttpStatus.CREATED);
    }

    @PutMapping("/books/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @Validated @RequestBody Book payload) {
        Book existing = service.getById(id);
        if (existing == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        Book updated = service.updateBook(id, payload);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        Book existing = service.getById(id);
        if (existing == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        service.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        Book b = service.getById(id);
        if (b == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(b);
    }

    @GetMapping("/books/search")
    public ResponseEntity<List<Book>> searchByTitle(@RequestParam(required = false) String title) {
        return ResponseEntity.ok(service.searchByTitle(title));
    }

    @GetMapping("/books/{id}/rating")
    public ResponseEntity<Map<String, Object>> getRating(@PathVariable Long id) {
        Book b = service.getById(id);
        if (b == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        double r = service.computeRating(b);
        Map<String, Object> m = new HashMap<>();
        m.put("bookId", id);
        m.put("rating", r);
        return ResponseEntity.ok(m);
    }

    @PostMapping("/authors/from-books")
    public ResponseEntity<List<Author>> authorsFromBooks(@RequestBody Map<String, List<Long>> payload) {
        List<Long> ids = payload.get("ids");
        if (ids == null) return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(service.authorsFromBookIds(ids));
    }
}
