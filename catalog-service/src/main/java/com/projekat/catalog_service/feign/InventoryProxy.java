package com.projekat.catalog_service.feign;

import com.projekat.catalog_service.dto.BookInventoryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="inventory-service")
public interface InventoryProxy {

    @GetMapping("book/{id}")
    public BookInventoryDTO getBookById(@PathVariable Integer id);
}
