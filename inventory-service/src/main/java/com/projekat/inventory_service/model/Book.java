package com.projekat.inventory_service.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "book", schema = "rzk_inventory")
public class Book {
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idbook", nullable = false)
    private Integer id;

    @Size(max = 45)
    @NotNull
    @Column(name = "name", nullable = false, length = 45)
    private String name;

    @NotNull
    @Column(name = "price", nullable = false, precision = 10)
    private Double price;

    @Column(name = "stock", columnDefinition = "int UNSIGNED not null")
    private Integer stock;

    @NotNull
    @Column(name = "active", nullable = false)
    private Byte active;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idpublisher", nullable = false)
    private Publisher publisher;

    @ManyToMany
    @JoinTable(name = "booksupplier", joinColumns = {@JoinColumn(name = "idbook")}, inverseJoinColumns = {@JoinColumn(name = "idsupplier")})
    private Set<Supplier> suppliers = new LinkedHashSet<>();


}