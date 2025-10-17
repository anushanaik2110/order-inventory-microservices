package com.example.inventoryservice.service;

import com.example.inventoryservice.factory.DefaultInventoryStrategy;
import com.example.inventoryservice.factory.InventoryStrategyFactory;

import com.example.inventoryservice.repository.BatchRepository;
import com.example.inventoryservice.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;


import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private BatchRepository batchRepository;

    private InventoryStrategyFactory factory;

    @BeforeEach
    void setup() {
        // Pass the mocked dependencies into DefaultInventoryStrategy
        DefaultInventoryStrategy defaultStrategy =
                new DefaultInventoryStrategy(productRepository, batchRepository);

        factory = new InventoryStrategyFactory(defaultStrategy);
    }

    @Test
    void testGetStrategyReturnsDefault() {
        assertTrue(factory.getStrategy("any") instanceof DefaultInventoryStrategy);
    }
}
