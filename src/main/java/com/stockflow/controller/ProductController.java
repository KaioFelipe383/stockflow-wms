package com.stockflow.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

import com.stockflow.dto.ProductRequest;
import com.stockflow.entity.Product;
import com.stockflow.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")

public class ProductController {
	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@PostMapping

	public ResponseEntity<Product> create(@Valid @RequestBody ProductRequest request) {

		Product product = new Product(request.getCode(), request.getName(), request.getDescription(),
				request.getUnitOfMeasure());

		return ResponseEntity.status(HttpStatus.CREATED).body(productService.save(product));
	}
}
