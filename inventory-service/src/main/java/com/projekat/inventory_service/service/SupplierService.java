package com.projekat.inventory_service.service;

import com.projekat.inventory_service.model.Book;
import com.projekat.inventory_service.model.Supplier;
import com.projekat.inventory_service.repository.BookRepository;
import com.projekat.inventory_service.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SupplierService {
    private final SupplierRepository supplierRepository;
    private final BookRepository bookRepository;
    public Supplier createSupplier(Supplier supplier) {

        return supplierRepository.save(supplier);
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public Supplier getSupplierById(Integer id) {
        return supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + id));
    }

    public Supplier updateSupplier(Integer id, Supplier supplier) {
        Supplier existing = getSupplierById(id);
        existing.setSupplierName(supplier.getSupplierName());
        return supplierRepository.save(existing);
    }

    public void deleteSupplier(Integer id) {
        Supplier supplier = getSupplierById(id);
        supplierRepository.delete(supplier);
    }

    @Transactional
    public void addBookToSupplier(Integer bookId, Integer supplierId) {

        Supplier supplier = supplierRepository.findById(supplierId)
                .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + supplierId));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + bookId));

        if (!supplier.getBooks().contains(book)) {
            supplier.getBooks().add(book);
        }

        if (!book.getSuppliers().contains(supplier)) {
            book.getSuppliers().add(supplier);
        }
        supplierRepository.save(supplier);
        bookRepository.save(book);
    }
}
