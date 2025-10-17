package com.example.inventoryservice.controller;

import com.example.inventoryservice.dto.BatchResponse;
import com.example.inventoryservice.dto.UpdateInventoryRequest;
import com.example.inventoryservice.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{productId}")
    public ResponseEntity<List<BatchResponse>> getBatches(@PathVariable Long productId) {
        return ResponseEntity.ok(inventoryService.getBatchesSortedByExpiry(productId));
    }

    @PostMapping("/update")
    public ResponseEntity<Void> updateInventory(@RequestBody UpdateInventoryRequest request) {
        inventoryService.updateInventory(request);
        return ResponseEntity.ok().build();
    }
}
