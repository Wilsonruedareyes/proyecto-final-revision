package com.seguridad.springsecuritydemo.repository;

import com.seguridad.springsecuritydemo.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByName(String name);
}
