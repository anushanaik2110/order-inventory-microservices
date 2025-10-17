package com.example.inventoryservice.factory;

import org.springframework.stereotype.Component;

@Component
public class InventoryStrategyFactory {
    private final DefaultInventoryStrategy defaultInventoryStrategy;

    public InventoryStrategyFactory(DefaultInventoryStrategy defaultInventoryStrategy) {
        this.defaultInventoryStrategy = defaultInventoryStrategy;
    }

    public InventoryStrategy getStrategy(String type) {
        // For now only default; extendable for future strategies
        return defaultInventoryStrategy;
    }
}
