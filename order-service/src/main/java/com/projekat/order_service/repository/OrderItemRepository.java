package com.projekat.order_service.repository;

import com.projekat.order_service.model.Orderitem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<Orderitem, Integer> {
}
