package com.projekat.catalog_service.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "book", schema = "rzk_catalog")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idbook", nullable = false)
    private Integer id;

    @Size(max = 45)
    @NotNull
    @Column(name = "name", nullable = false, length = 45)
    private String name;

    @Size(max = 500)
    @NotNull
    @Column(name = "description", nullable = false, length = 500)
    private String description;

    @Size(max = 100)
    @Column(name = "coverImg", length = 100)
    private String coverImg;

    @Column(name = "idPublisher")
    private Integer idPublisher;

    @ManyToMany
    @JoinTable(name = "bookauthor",
            joinColumns = {@JoinColumn(name = "idbook")},
            inverseJoinColumns = {@JoinColumn(name = "idauthor")})
    @JsonManagedReference
    private Set<Author> authors = new LinkedHashSet<>();


}