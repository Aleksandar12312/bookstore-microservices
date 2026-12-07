package com.projekat.inventory_service.repository;

import com.projekat.inventory_service.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier,Integer> {


}
