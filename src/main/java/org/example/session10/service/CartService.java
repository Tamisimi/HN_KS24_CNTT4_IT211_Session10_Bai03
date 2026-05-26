package org.example.session10.service;

import lombok.extern.slf4j.Slf4j;
import org.example.session10.dto.CartItemDTO;
import org.example.session10.entity.CartItem;
import org.example.session10.repository.CartItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class CartService {

    private final CartItemRepository repository;

    public CartService(CartItemRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CartItem addToCart(CartItemDTO dto) {
        log.info("Nhận request thêm vào giỏ hàng - User: {}, Product: {}, Quantity: {}",
                dto.getUserId(), dto.getProductId(), dto.getQuantity());

        CartItem existingItem = repository.findByUserIdAndProductId(dto.getUserId(), dto.getProductId())
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + dto.getQuantity());
            CartItem saved = repository.save(existingItem);
            log.info("Cộng dồn số lượng thành công - CartItem ID: {}", saved.getId());
            return saved;
        } else {
            CartItem newItem = new CartItem();
            newItem.setUserId(dto.getUserId());
            newItem.setProductId(dto.getProductId());
            newItem.setQuantity(dto.getQuantity());
            CartItem saved = repository.save(newItem);
            log.info("Thêm mới sản phẩm vào giỏ hàng thành công - CartItem ID: {}", saved.getId());
            return saved;
        }
    }

    public List<CartItem> getCartByUserId(String userId) {
        log.info("Lấy giỏ hàng của user: {}", userId);
        return repository.findByUserId(userId);
    }
}