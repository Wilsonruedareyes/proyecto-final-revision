package com.seguridad.springsecuritydemo.repository;

import com.seguridad.springsecuritydemo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Buscar por nombre o descripción (simple)
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :kw, '%')) OR LOWER(p.description) LIKE LOWER(CONCAT('%', :kw, '%'))")
    List<Product> searchByKeyword(@Param("kw") String keyword);

    List<Product> findByCategoryId(Long categoryId);
}
