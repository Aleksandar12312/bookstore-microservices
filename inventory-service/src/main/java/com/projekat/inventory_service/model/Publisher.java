package com.projekat.inventory_service.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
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
@Table(name = "publisher", schema = "rzk_inventory")
public class Publisher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpublisher", nullable = false)
    private Integer id;

    @Size(max = 45)
    @NotNull
    @Column(name = "publisherName", nullable = false, length = 45)
    private String publisherName;

    @OneToMany(cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<com.projekat.inventory_service.model.Book> books = new LinkedHashSet<>();
}