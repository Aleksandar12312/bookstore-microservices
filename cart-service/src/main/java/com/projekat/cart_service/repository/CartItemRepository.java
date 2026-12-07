package com.projekat.cart_service.repository;

import com.projekat.cart_service.model.Cartitem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<Cartitem,Integer> {
}
