package org.example.session10.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CreateOrderDTO {
    private Long userId;
    private Double totalAmount;
}