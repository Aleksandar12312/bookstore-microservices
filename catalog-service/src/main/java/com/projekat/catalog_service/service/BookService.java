package com.projekat.catalog_service.service;

import com.projekat.catalog_service.dto.BookDTO;
import com.projekat.catalog_service.dto.BookInventoryDTO;
import com.projekat.catalog_service.dto.FullBookDTO;
import com.projekat.catalog_service.exception.AuthorNotFoundException;
import com.projekat.catalog_service.exception.BookNotFoundException;
import com.projekat.catalog_service.feign.InventoryProxy;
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
public class BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final InventoryProxy inventoryProxy;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Integer id) {
        return bookRepository.findById(id);
    }

    @Transactional
    public Book createBook(BookDTO request) {
        Book book = new Book();
        book.setName(request.getName());
        book.setDescription(request.getDescription());
        book.setCoverImg(request.getCoverImg());
        book.setIdPublisher(request.getIdPublisher());
        Set<Integer> authorIds = request.getAuthors();
        Set<Author> authors = new HashSet<>();

        if(authorIds != null && !authorIds.isEmpty()) {
            for (Integer authorId : authorIds) {
                Author author = authorRepository.findById(authorId)
                        .orElseThrow(() -> new AuthorNotFoundException("Author not found with id: " + authorId));
                authors.add(author);

                author.getBooks().add(book);
            }
        }
        book.setAuthors(authors);
        return bookRepository.save(book);
    }

    @Transactional
    public void deleteBook(Integer id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));


        for (Author author : book.getAuthors()) {
            author.getBooks().remove(book);
        }
        bookRepository.delete(book);
    }

    @Transactional
    public Book mergeAuthor(Integer bookId, Integer authorId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + bookId));

        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new AuthorNotFoundException("Author not found with id: " + authorId));


        book.getAuthors().add(author);


        author.getBooks().add(book);

        return bookRepository.save(book);
    }

    public List<Book> findByName(String name) {
        return bookRepository.findByName(name);
    }

    @Transactional(readOnly = true)
    public FullBookDTO getFullBook(Integer id) {

        //  Uzmi podatke iz catalog baze
        Book catalogBook = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found in catalog"));

        // Uzmi podatke iz inventory servisa
        BookInventoryDTO inventoryBook = inventoryProxy.getBookById(id);

        //  Spoji podatke
        FullBookDTO fullBook = new FullBookDTO();
        // Catalog deo
        fullBook.setId(catalogBook.getId());
        fullBook.setName(catalogBook.getName());
        fullBook.setDescription(catalogBook.getDescription());
        fullBook.setCoverImg(catalogBook.getCoverImg());
        fullBook.setIdPublisher(catalogBook.getIdPublisher());

        // Inventory deo
        fullBook.setPrice(inventoryBook.getPrice());
        fullBook.setStock(inventoryBook.getStock());
        fullBook.setActive(inventoryBook.getActive());

        return fullBook;
    }

}
