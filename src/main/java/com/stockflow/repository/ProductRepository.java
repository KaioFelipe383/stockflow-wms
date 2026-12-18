package com.stockflow.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stockflow.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

	Optional<Product> findByCode(String code);
}
