package org.example.session10.repository;

import org.example.session10.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    @Modifying
    @Query("UPDATE Product p SET p.q    uantity = p.quantity - :qty WHERE p.sku = :sku")
    int exportProduct(@Param("sku") String sku, @Param("qty") Long qty);

    List<Product> findByQuantityLessThan(int quantity);
}