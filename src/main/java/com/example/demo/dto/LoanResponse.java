package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanResponse {
    private String guid;
    private Boolean isActive;
    private Double amount;
    private OffsetDateTime createdAt;
}
