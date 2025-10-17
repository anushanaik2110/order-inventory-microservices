package com.example.orderservice.service.client;

import org.springframework.stereotype.Component;

@Component
public class InventoryServiceFactory {

    private final RestInventoryService restInventoryService;

    public InventoryServiceFactory(RestInventoryService restInventoryService) {
        this.restInventoryService = restInventoryService;
    }

    public InventoryService getInventoryService(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Inventory service type cannot be null");
        }

        switch (type) {
            case "REST":
                return restInventoryService;
            // case "GRPC":
            //     return grpcInventoryService;
            default:
                throw new IllegalArgumentException("Unknown inventory service type: " + type);
        }
    }
}
