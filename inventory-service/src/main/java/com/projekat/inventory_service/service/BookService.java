package com.projekat.inventory_service.service;

import com.projekat.inventory_service.dto.BookCatalogDTO;
import com.projekat.inventory_service.dto.BookInventoryDTO;
import com.projekat.inventory_service.exception.BookNotFoundException;
import com.projekat.inventory_service.feign.CatalogProxy;
import com.projekat.inventory_service.model.Book;
import com.projekat.inventory_service.model.Supplier;
import com.projekat.inventory_service.repository.BookRepository;
import com.projekat.inventory_service.repository.PublisherRepository;
import com.projekat.inventory_service.repository.SupplierRepository;
import feign.FeignException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final PublisherRepository publisherRepository;
    private final SupplierRepository supplierRepository;
    private final CatalogProxy catalogProxy;

    public BookCatalogDTO getCatalogBook(Integer catalogBookId){
        return catalogProxy.getBookById(catalogBookId);
    }
    public Book createBook(@Valid BookInventoryDTO bookInventoryDTO) {
        // Provera da li knjiga postoji u catalog-service
        BookCatalogDTO catalogBook = verifyBookExistsInCatalog(bookInventoryDTO.getCatalogBookId());

        Book book = mapToBookEntity(bookInventoryDTO, catalogBook);

        Set<Supplier> suppliers = linkSuppliers(bookInventoryDTO.getSupplierIds(), book);
        book.setSuppliers(suppliers);

        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Integer id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));
    }

    public Book updateBook(Integer id, BookInventoryDTO bookInventoryDTO) {
        Book book = getBookById(id);

        // Update podataka
        book.setName(bookInventoryDTO.getName());
        book.setPrice(bookInventoryDTO.getPrice());
        book.setStock(bookInventoryDTO.getStock());
        book.setActive(bookInventoryDTO.getActive());

        // Update publisher
        if (bookInventoryDTO.getPublisherId() != null) {
            publisherRepository.findById(bookInventoryDTO.getPublisherId())
                    .ifPresent(book::setPublisher);
        }


        Set<Supplier> suppliers = new LinkedHashSet<>();
        if (bookInventoryDTO.getSupplierIds() != null && !bookInventoryDTO.getSupplierIds().isEmpty()) {
            suppliers = bookInventoryDTO.getSupplierIds().stream()
                    .map(supplierRepository::findById)
                    .filter(java.util.Optional::isPresent)
                    .map(java.util.Optional::get)
                    .collect(Collectors.toCollection(LinkedHashSet::new));
        }

        for (Supplier oldSupplier : book.getSuppliers()) {
            oldSupplier.getBooks().remove(book);
        }

        book.setSuppliers(suppliers);

        for (Supplier s : suppliers) {
            s.getBooks().add(book);
        }

        return bookRepository.save(book);
    }

    public void deleteBook(Integer id) {
        Book book = getBookById(id);

        for (Supplier s : book.getSuppliers()) {
            s.getBooks().remove(book);
        }

        bookRepository.delete(book);
    }

//PRIVATNE METODE!!!!!
private BookCatalogDTO verifyBookExistsInCatalog(Integer catalogBookId) {
    try {
        BookCatalogDTO catalogBook = catalogProxy.getBookById(catalogBookId);
        if (catalogBook == null) {
            throw new BookNotFoundException("Book not found in catalog service with id: " + catalogBookId);
        }
        return catalogBook;
    } catch (FeignException.NotFound e) {
        throw new BookNotFoundException("Book not found in catalog service with id: " + catalogBookId);
    }
}
private Book mapToBookEntity(BookInventoryDTO bookInventoryDTO, BookCatalogDTO catalogBook) {
    Book book = new Book();
    book.setId(bookInventoryDTO.getCatalogBookId());
    book.setName(catalogBook.getName()); // naziv iz catalog-service
    book.setPrice(bookInventoryDTO.getPrice());
    book.setStock(bookInventoryDTO.getStock());
    book.setActive(bookInventoryDTO.getActive());

    if (bookInventoryDTO.getPublisherId() != null) {
        publisherRepository.findById(bookInventoryDTO.getPublisherId())
                .ifPresent(book::setPublisher);
    }

    return book;
}
    private Set<Supplier> linkSuppliers(List<Integer> supplierIds, Book book) {
        Set<Supplier> suppliers = new LinkedHashSet<>();
        if (supplierIds != null && !supplierIds.isEmpty()) {
            suppliers = supplierIds.stream()
                    .map(supplierRepository::findById)
                    .filter(java.util.Optional::isPresent)
                    .map(java.util.Optional::get)
                    .collect(Collectors.toCollection(LinkedHashSet::new));
        }
        // Dodavanje knjige u supplier.books
        for (Supplier s : suppliers) {
            s.getBooks().add(book);
        }
        return suppliers;
    }
}
