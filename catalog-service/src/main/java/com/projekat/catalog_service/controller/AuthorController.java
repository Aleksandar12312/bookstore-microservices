package com.projekat.catalog_service.controller;

import com.projekat.catalog_service.dto.AuthorDTO;
import com.projekat.catalog_service.model.Author;
import com.projekat.catalog_service.model.Book;
import com.projekat.catalog_service.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;


@RestController
@RequiredArgsConstructor
@RequestMapping("/author")
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<Author> createAuthor(@RequestBody @Valid AuthorDTO request) {
        Author author = new Author();
        author.setName(request.getName());

        Author savedAuthor = authorService.createAuthor(author, request.getBooks());
        return ResponseEntity.ok(savedAuthor);
    }

    @GetMapping
    public ResponseEntity<List<Author>> getAllAuthors() {
        return ResponseEntity.ok(authorService.getAllAuthors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Author> getAuthorById(@PathVariable Integer id) {
        return authorService.getAuthorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Integer id) {
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{authorId}/books")
    public ResponseEntity<Set<Book>> getBooksByAuthor(@PathVariable Integer authorId) {
        return ResponseEntity.ok(authorService.getBooksByAuthorId(authorId));
    }

    @PostMapping("/{authorId}/books/{bookId}")
    public ResponseEntity<Author> addBookToAuthor(@PathVariable Integer authorId, @PathVariable Integer bookId) {
        return ResponseEntity.ok(authorService.mergeBook(authorId, bookId));
    }
}
