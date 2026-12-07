package com.projekat.inventory_service.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "supplier", schema = "rzk_inventory")
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idsupplier", nullable = false)
    private Integer id;

    @Size(max = 45)
    @Column(name = "supplierName", length = 45)
    private String supplierName;

    @ManyToMany(mappedBy = "suppliers")
    @JsonIgnore
    private Set<com.projekat.inventory_service.model.Book> books = new LinkedHashSet<>();


}