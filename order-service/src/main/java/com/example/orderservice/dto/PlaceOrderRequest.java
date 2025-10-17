package com.example.orderservice.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlaceOrderRequest {
    private List<OrderLineDto> lines;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderLineDto {
        private Long productId;
        private int quantity;
        private String batchCode;
    }

}
