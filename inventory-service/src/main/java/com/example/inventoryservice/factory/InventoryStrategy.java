package com.example.inventoryservice.factory;

import com.example.inventoryservice.dto.UpdateInventoryRequest;

public interface InventoryStrategy {
    void updateInventory(UpdateInventoryRequest request);
}
