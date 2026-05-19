package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public Book saveBook(Book book) {
        book.setTitle(book.getTitle().toUpperCase());
        return repository.save(book);
    }

    public Book updateBook(Long id, Book bookDetails) {
        return repository.findById(id)
                .map(existingBook -> {
                    existingBook.setTitle(bookDetails.getTitle().toUpperCase());
                    existingBook.setAuthor(bookDetails.getAuthor());
                    existingBook.setIsbn(bookDetails.getIsbn());
                    existingBook.setPrice(bookDetails.getPrice());
                    return repository.save(existingBook);
                }).orElseGet(() -> {
                    bookDetails.setId(id); // This was causing the error
                    return repository.save(bookDetails);
                });
    }

    public void deleteBook(Long id) {
        repository.deleteById(id);
    }
}