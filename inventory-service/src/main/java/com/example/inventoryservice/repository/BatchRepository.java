package com.example.inventoryservice.repository;

import com.example.inventoryservice.model.Batch;
import com.example.inventoryservice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BatchRepository extends JpaRepository<Batch, Long> {
    List<Batch> findByProductOrderByExpiryDateAsc(Product product);
}
