package com.projekat.catalog_service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


import java.util.Set;

@Getter
@Setter
@RequiredArgsConstructor
public class AuthorDTO {

    @NotNull
    private String name;
    private Set<Integer> books;
}
