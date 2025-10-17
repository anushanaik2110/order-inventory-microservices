package com.example.inventoryservice.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BatchResponse {
    private Long id;
    private String batchCode;
    private int quantity;
    private LocalDate expiryDate;
}
