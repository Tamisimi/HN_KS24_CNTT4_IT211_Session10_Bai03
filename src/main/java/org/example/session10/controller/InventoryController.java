package org.example.session10.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.session10.dto.ImportExportDTO;
import org.example.session10.dto.ProductDTO;
import org.example.session10.entity.Product;
import org.example.session10.entity.WarehouseKeeper;
import org.example.session10.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/products")
    public ResponseEntity<Product> createProduct(@RequestBody ProductDTO dto) {
        return ResponseEntity.ok(inventoryService.createProduct(dto));
    }

    @PostMapping("/keepers")
    public ResponseEntity<WarehouseKeeper> createKeeper(@RequestParam String fullName,
                                                        @RequestParam String staffCode) {
        return ResponseEntity.ok(inventoryService.createKeeper(fullName, staffCode));
    }

    @PostMapping("/inventory/import")
    public ResponseEntity<Product> importProduct(@RequestBody ImportExportDTO dto) {
        return ResponseEntity.ok(inventoryService.importProduct(dto));
    }

    @PostMapping("/inventory/export")
    public ResponseEntity<Product> exportProduct(@RequestBody ImportExportDTO dto) {
        return ResponseEntity.ok(inventoryService.exportProduct(dto));
    }

    @GetMapping("/inventory/low-stock")
    public ResponseEntity<List<Product>> getLowStock() {
        return ResponseEntity.ok(inventoryService.getLowStockProducts());
    }
}