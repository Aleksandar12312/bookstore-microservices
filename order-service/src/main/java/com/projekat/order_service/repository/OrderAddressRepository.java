package com.projekat.order_service.repository;

import com.projekat.order_service.model.Orderaddress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderAddressRepository extends JpaRepository<Orderaddress, Integer> {
}
