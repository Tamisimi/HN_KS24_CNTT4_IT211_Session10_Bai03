package org.example.session10.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CreateAccountDTO {
    private Long userId;
    private Double balance;
}