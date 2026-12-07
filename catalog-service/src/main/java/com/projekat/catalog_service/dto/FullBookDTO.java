package com.projekat.catalog_service.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class FullBookDTO {
    @NotNull
    private Integer id;
    @NotNull
    private String name;

    @Size(max = 500)
    @NotNull
    private String description;
    @Size(max = 100)
    @Column(name = "coverImg", length = 100)
    private String coverImg;
    @Column(name = "idPublisher")
    private Integer idPublisher;

    private Set<Integer> authors;

    @NotNull
    private Double price;
    @NotNull
    private Integer stock;
    @NotNull
    private Byte active;

    private Integer publisherId;
}
