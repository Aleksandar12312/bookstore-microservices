package com.projekat.catalog_service.controller;

import com.projekat.catalog_service.dto.BookDTO;
import com.projekat.catalog_service.dto.FullBookDTO;
import com.projekat.catalog_service.model.Book;
import com.projekat.catalog_service.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/book")
public class BookController {
    private final BookService bookService;
    @GetMapping("/books")
    public List<Book> getBooksByName(@RequestParam String name) {
        if (name != null) {
            return bookService.findByName(name);
        }
        return bookService.getAllBooks();
    }
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Integer id) {
       return new ResponseEntity<Book>(bookService.getBookById(id).get(),HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody BookDTO request) {
        return new ResponseEntity<>(bookService.createBook(request), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Integer id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{bookId}/authors/{authorId}")
    public ResponseEntity<Book> addAuthorToBook(@PathVariable Integer bookId, @PathVariable Integer authorId) {
        return ResponseEntity.ok(bookService.mergeAuthor(bookId, authorId));
    }
    @GetMapping("/full/{id}")
    public ResponseEntity<FullBookDTO> getFullBook(@PathVariable Integer id) {
        return ResponseEntity.ok(bookService.getFullBook(id));
    }



}
