package com.projekat.inventory_service.controller;

import com.projekat.inventory_service.dto.BookCatalogDTO;
import com.projekat.inventory_service.dto.BookInventoryDTO;
import com.projekat.inventory_service.model.Book;
import com.projekat.inventory_service.service.BookService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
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

    @GetMapping("/catalog/{catalogId}")//probna klasa za testiranje
    public ResponseEntity<BookCatalogDTO> getCatalogBook(@PathVariable Integer catalogId){
        return new ResponseEntity<>(bookService.getCatalogBook(catalogId),HttpStatus.OK);
    }
    @RateLimiter(name="createBook",fallbackMethod = "createBookFallBack")
    @PostMapping()
    public ResponseEntity<Book> createBook(
            @RequestBody BookInventoryDTO bookInventoryDTO) {
        Book createdBook = bookService.createBook(bookInventoryDTO);
        return ResponseEntity.ok(createdBook);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Integer id) {
        return bookService.getBookById(id);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Integer id, @RequestBody BookInventoryDTO bookInventoryDTO) {
        return bookService.updateBook(id, bookInventoryDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Integer id) {
        bookService.deleteBook(id);
    }


    public ResponseEntity<Book> createBookFallBack(Exception e) {
        return new ResponseEntity<>(HttpStatus.TOO_MANY_REQUESTS);
    }
}
