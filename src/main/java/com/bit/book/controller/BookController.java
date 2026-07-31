// src/main/java/com/example/demo/controller/BookController.java
package com.bit.book.controller;
import com.bit.book.entity.Book;
import com.bit.book.repository.BookRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/books")
public class BookController {
    private final BookRepository repo;
    public BookController(BookRepository repo) {
        this.repo = repo;
    }
    @GetMapping
    public List<Book> getAll() {
        return repo.findAll();
    }
    @PostMapping
    public Book create(@RequestBody Book book) {
        return repo.save(book);
    }
    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }
    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book book) {
        Book existing = repo.findById(id).orElseThrow();
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        return repo.save(existing);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}