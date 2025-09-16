package me.nthquyen.project.kafka.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderRequest {
    private String productName;
    private int quantity;
    private BigDecimal price;
}
