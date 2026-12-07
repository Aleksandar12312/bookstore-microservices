package com.projekat.inventory_service.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class AuthorDTO {
    @NotNull
    private String name;

    @Valid
    private BookCatalogDTO books;
}
