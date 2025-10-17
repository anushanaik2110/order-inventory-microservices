package com.example.inventoryservice.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Batch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String batchCode;

    private int quantity;

    private LocalDate expiryDate;

    @ManyToOne(fetch = FetchType.LAZY)
    private Product product;
}
