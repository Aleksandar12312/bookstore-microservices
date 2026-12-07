package com.projekat.inventory_service.feign;

import com.projekat.inventory_service.dto.AuthorDTO;
import com.projekat.inventory_service.dto.BookCatalogDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@FeignClient(name="catalog-service")
public interface CatalogProxy {

    @GetMapping("book/books")
    public List<BookCatalogDTO> getBooksByName(@RequestParam(required = false) String name);

    @GetMapping("book/{id}")
    public BookCatalogDTO getBookById(@PathVariable Integer id);

    @GetMapping("/{id}")
    public AuthorDTO getAuthorById(@PathVariable Integer id);
}
