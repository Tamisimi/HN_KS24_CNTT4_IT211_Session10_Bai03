package org.example.session10.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class PaymentRequestDTO {
    private Long orderId;
    private Long userId;
    private Double amount;
}