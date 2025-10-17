package com.example.inventoryservice.service;

import com.example.inventoryservice.dto.BatchResponse;
import com.example.inventoryservice.dto.UpdateInventoryRequest;
import com.example.inventoryservice.factory.InventoryStrategyFactory;
import com.example.inventoryservice.model.Batch;
import com.example.inventoryservice.model.Product;
import com.example.inventoryservice.repository.BatchRepository;
import com.example.inventoryservice.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryService {

    private final ProductRepository productRepository;
    private final BatchRepository batchRepository;
    private final InventoryStrategyFactory strategyFactory;

    public InventoryService(ProductRepository productRepository, BatchRepository batchRepository, InventoryStrategyFactory strategyFactory) {
        this.productRepository = productRepository;
        this.batchRepository = batchRepository;
        this.strategyFactory = strategyFactory;
    }

    public List<BatchResponse> getBatchesSortedByExpiry(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));
        List<Batch> batches = batchRepository.findByProductOrderByExpiryDateAsc(product);
        return batches.stream().map(b -> new BatchResponse(b.getId(), b.getBatchCode(), b.getQuantity(), b.getExpiryDate())).collect(Collectors.toList());
    }

    @Transactional
    public void updateInventory(UpdateInventoryRequest request) {
        strategyFactory.getStrategy("default").updateInventory(request);
    }
}
