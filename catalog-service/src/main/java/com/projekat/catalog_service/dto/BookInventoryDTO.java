package com.projekat.catalog_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Setter
@Getter
@AllArgsConstructor
public class BookInventoryDTO {
    @NotNull
    private String name;
    @NotNull
    private Double price;
    @NotNull
    private Integer stock;
    @NotNull
    private Byte active;

}
