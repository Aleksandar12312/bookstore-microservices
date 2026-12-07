package com.projekat.catalog_service.service;

import com.projekat.catalog_service.exception.AuthorNotFoundException;
import com.projekat.catalog_service.exception.BookNotFoundException;
import com.projekat.catalog_service.model.Author;
import com.projekat.catalog_service.model.Book;
import com.projekat.catalog_service.repository.AuthorRepository;
import com.projekat.catalog_service.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;


    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public Optional<Author> getAuthorById(Integer id) {
        return authorRepository.findById(id);
    }

    @Transactional
    public Author createAuthor(Author author, Set<Integer> bookIds) {
        Set<Book> books = new HashSet<>();

        if (bookIds != null && !bookIds.isEmpty()) {
            for (Integer bookId : bookIds) {
                Book book = bookRepository.findById(bookId)
                        .orElseThrow(() -> new BookNotFoundException(
                                "Book not found with id: " + bookId));

                books.add(book);
                book.getAuthors().add(author);
            }
        }

        author.setBooks(books);

        return authorRepository.save(author);
    }


    @Transactional
    public void deleteAuthor(Integer id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new AuthorNotFoundException(
                        "Author not found with id: " + id));

        for (Book book : author.getBooks()) {
            book.getAuthors().remove(author);
        }
        authorRepository.delete(author);
    }
    @Transactional(readOnly = true)
    public Set<Book> getBooksByAuthorId(Integer authorId) {

        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new AuthorNotFoundException(
                        "Author not found with id: " + authorId));

        return author.getBooks();
    }
    @Transactional
    public Author mergeBook(Integer authorId, Integer bookId) {
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new AuthorNotFoundException(
                        "Author not found with id: " + authorId));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(
                        "Book not found with id: " + bookId));

        // Dodaj knjigu autoru
        author.getBooks().add(book);

        // Obostrana veza – dodaj autora knjizi
        book.getAuthors().add(author);

        // Sačuvaj autora (knjiga se automatski ažurira zbog transactional i merge)
        return authorRepository.save(author);
    }
}
