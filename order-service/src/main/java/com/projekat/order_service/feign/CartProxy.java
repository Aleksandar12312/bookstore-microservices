package com.projekat.order_service.feign;

import com.projekat.order_service.dto.CartItemDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Set;

@FeignClient(name="cart-service")
public interface CartProxy {
    @GetMapping("/cart/user/{idUser}/items")
    public Set<CartItemDTO> getCartItems(@PathVariable Integer idUser);
}
