package com.example.inventoryservice.config;

import com.example.inventoryservice.model.Batch;
import com.example.inventoryservice.model.Product;
import com.example.inventoryservice.repository.BatchRepository;
import com.example.inventoryservice.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;

@Component
public class DataLoader {

    private final ProductRepository productRepository;
    private final BatchRepository batchRepository;

    public DataLoader(ProductRepository productRepository, BatchRepository batchRepository) {
        this.productRepository = productRepository;
        this.batchRepository = batchRepository;
    }

    @PostConstruct
    public void load() {
        Product p = Product.builder().id(1L).name("Sample Product").build();
        productRepository.save(p);

        Batch b1 = Batch.builder().batchCode("BATCH-001").quantity(100).expiryDate(LocalDate.now().plusDays(10)).product(p).build();
        Batch b2 = Batch.builder().batchCode("BATCH-002").quantity(50).expiryDate(LocalDate.now().plusDays(30)).product(p).build();
        batchRepository.saveAll(Arrays.asList(b1, b2));
    }
}
