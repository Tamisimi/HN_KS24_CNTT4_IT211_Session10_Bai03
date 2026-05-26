package org.example.session10.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ImportExportDTO {
    private String sku;
    private Long quantity;
    private Long keeperId;
}