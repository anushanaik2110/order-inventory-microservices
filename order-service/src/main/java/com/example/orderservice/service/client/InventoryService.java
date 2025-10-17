package com.example.orderservice.service.client;

import com.example.orderservice.dto.PlaceOrderRequest;

public interface InventoryService {
    void updateInventory(PlaceOrderRequest request);
}
