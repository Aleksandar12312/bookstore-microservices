package com.projekat.cart_service.feign;

import com.projekat.cart_service.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="user-service")
public interface UserProxy {
    @GetMapping("/user/{username}")
    public ResponseEntity<UserDTO> getUserByUsername(@RequestParam String username);
}
