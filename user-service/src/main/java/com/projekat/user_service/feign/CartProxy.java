package com.projekat.user_service.feign;

import com.projekat.user_service.dto.CartDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name="cart-service")
public interface CartProxy {

    @PostMapping("/cart/createCart/{idUser}")
    public CartDTO createCartForUser(@PathVariable Integer idUser);
}
