package org.example.session10.service;

import lombok.extern.slf4j.Slf4j;
import org.example.session10.dto.ImportExportDTO;
import org.example.session10.dto.ProductDTO;
import org.example.session10.entity.Product;
import org.example.session10.entity.WarehouseKeeper;
import org.example.session10.repository.ProductRepository;
import org.example.session10.repository.WarehouseKeeperRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    public InventoryService(ProductRepository productRepository,
                            WarehouseKeeperRepository keeperRepository) {
        this.productRepository = productRepository;
        this.keeperRepository = keeperRepository;
    }

    @Transactional
    public Product createProduct(ProductDTO dto) {
        log.info("Tạo sản phẩm mới: {}", dto.getName());
        Product product = new Product();
        product.setName(dto.getName());
        product.setQuantity(dto.getQuantity());
        product.setSku(dto.getSku());
        return productRepository.save(product);
    }

    @Transactional
    public WarehouseKeeper createKeeper(String fullName, String staffCode) {
        log.info("Tạo nhân viên kho: {}", fullName);
        WarehouseKeeper keeper = new WarehouseKeeper();
        keeper.setFullName(fullName);
        keeper.setStaffCode(staffCode);
        return keeperRepository.save(keeper);
    }

    @Transactional
    public Product importProduct(ImportExportDTO dto) {
        log.info("Nhập kho - SKU: {}, SL: {}", dto.getSku(), dto.getQuantity());

        Product product = productRepository.findBySku(dto.getSku())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sản phẩm SKU: " + dto.getSku()));

        product.setQuantity(product.getQuantity() + dto.getQuantity());
        return productRepository.save(product);
    }

    @Transactional
    public Product exportProduct(ImportExportDTO dto) {
        log.info("Xuất kho - SKU: {}, SL: {}", dto.getSku(), dto.getQuantity());

        Product product = productRepository.findBySku(dto.getSku())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sản phẩm SKU: " + dto.getSku()));

        if (product.getQuantity() < dto.getQuantity()) {
            log.warn("Số lượng xuất vượt tồn kho - SKU: {}, Yêu cầu: {}, Tồn: {}",
                    dto.getSku(), dto.getQuantity(), product.getQuantity());
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }

        productRepository.exportProduct(dto.getSku(), dto.getQuantity());
        return productRepository.findBySku(dto.getSku()).orElse(product);
    }

    public List<Product> getLowStockProducts() {
        log.info("Kiểm kê sản phẩm tồn kho thấp (< 5)");
        return productRepository.findByQuantityLessThan(5);
    }
}