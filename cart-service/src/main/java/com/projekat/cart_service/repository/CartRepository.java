package com.projekat.cart_service.repository;

import com.projekat.cart_service.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart,Integer> {
    Optional<Cart> findByIdUser(Integer idUser);
}
