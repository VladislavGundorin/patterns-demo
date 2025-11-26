package org.example.patterns.service;

import org.example.patterns.model.Book;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BookService {

    private final Map<Long, Book> books = new HashMap<>();

    @PostConstruct
    public void init() {
        books.put(1L, new Book(1L, "Clean Code", 1500.0));
        books.put(2L, new Book(2L, "Effective Java", 2000.0));
        books.put(3L, new Book(3L, "Spring in Action", 1800.0));
    }

    public Book getById(Long id) {
        return books.get(id);
    }
    public List<Book> getAll() {
        return new ArrayList<>(books.values());
    }
}