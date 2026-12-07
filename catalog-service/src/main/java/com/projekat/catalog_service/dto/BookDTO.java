package com.projekat.catalog_service.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@RequiredArgsConstructor
public class BookDTO {
    @Size(max = 45)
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
}
