package com.projekat.order_service.feign;

import com.projekat.order_service.dto.AddressDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="user-service")
public interface UserProxy {

    @GetMapping("/user/{userId}/address")
    public AddressDTO getAddressByUserId(@PathVariable Integer userId);
}
