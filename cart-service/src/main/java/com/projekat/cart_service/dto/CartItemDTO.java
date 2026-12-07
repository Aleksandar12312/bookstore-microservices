package com.projekat.cart_service.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CartItemDTO {

    @NotNull
    private Integer idBook;

    @NotNull
    private Integer quantity;

    @NotNull
    private Double price;

}

