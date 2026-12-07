package com.projekat.inventory_service.repository;

import com.projekat.inventory_service.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Integer> {
}
