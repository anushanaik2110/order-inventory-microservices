package com.example.inventoryservice.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateInventoryRequest {
    private Long productId;
    private List<OrderLine> lines;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderLine {
        private String batchCode; // optional: identify which batch to reduce, if null use FIFO by expiry
        private int quantity;
    }
}
