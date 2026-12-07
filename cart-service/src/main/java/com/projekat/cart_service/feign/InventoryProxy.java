package com.projekat.cart_service.feign;


import com.projekat.cart_service.dto.InventoryBookDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="inventory-service")
public interface InventoryProxy {

    @GetMapping("/book/{id}")
    public InventoryBookDTO getBookById(@PathVariable Integer id);
}
