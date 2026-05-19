package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/books") // "v1" is industry standard for versioning
public class BookController {
    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public List<Book> fetchAll() {
        return service.getAllBooks();
    }

    @PostMapping("/add")
    public Book create(@RequestBody Book book) {
        return service.saveBook(book);
    }
    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book bookDetails) {
        return service.updateBook(id, bookDetails);
    }

    @DeleteMapping("/{id}")
    public String remove(@PathVariable Long id) {
        service.deleteBook(id);
        return "Book deleted successfully!";
    }
}