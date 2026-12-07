package com.projekat.catalog_service.repository;

import com.projekat.catalog_service.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author,Integer> {

}
