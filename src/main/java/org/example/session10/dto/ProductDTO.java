package org.example.session10.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ProductDTO {
    private String name;
    private Long quantity;
    private String sku;
}