package com.example.booksapi.store;

import com.example.booksapi.model.Author;
import com.example.booksapi.model.Book;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Component
public class InMemoryStore {
    private final Map<Long, Book> books = new LinkedHashMap<>();
    private final Map<String, Author> authorsByName = new HashMap<>();
    private final AtomicLong bookId = new AtomicLong(1);
    private final AtomicLong authorId = new AtomicLong(1);

    public Book saveBook(Book b) {
        if (b.getId() == null) b.setId(bookId.getAndIncrement());
        books.put(b.getId(), b);
        ensureAuthorExists(b.getAuthor());
        return b;
    }

    public Optional<Book> findBook(Long id) { return Optional.ofNullable(books.get(id)); }
    public void deleteBook(Long id) { books.remove(id); }
    public List<Book> findByTitleContains(String title) {
        if (title == null || title.isBlank()) return new ArrayList<>(books.values());
        String q = title.toLowerCase();
        return books.values().stream().filter(b -> b.getTitle() != null && b.getTitle().toLowerCase().contains(q)).collect(Collectors.toList());
    }

    private void ensureAuthorExists(String name) {
        if (name == null) return;
        authorsByName.computeIfAbsent(name, n -> new Author(authorId.getAndIncrement(), n));
    }

    public List<Author> authorsFromBookIds(List<Long> ids) {
        LinkedHashSet<String> names = new LinkedHashSet<>();
        for (Long id : ids) {
            Book b = books.get(id);
            if (b != null && b.getAuthor() != null) names.add(b.getAuthor());
        }
        return names.stream().map(authorsByName::get).filter(Objects::nonNull).collect(Collectors.toList());
    }
}
