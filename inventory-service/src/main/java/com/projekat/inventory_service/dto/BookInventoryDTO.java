package com.projekat.inventory_service.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
public class BookInventoryDTO {
    @NotNull
    @Size(min = 1, max = 100)
    private String name;
    @NotNull
    @Min(0)
    private Double price;
    @NotNull
    @Min(0)
    private Integer stock;
    @NotNull
    private Byte active;

    private Integer publisherId;
    private List<Integer> supplierIds;

    @NotNull
    private Integer catalogBookId;


}
