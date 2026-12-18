package com.stockflow.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.stockflow.entity.Product;
import com.stockflow.repository.ProductRepository;

@Service
public class ProductService {

	private ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	public Product save(Product product) {
		Optional<Product> produtoExistente = productRepository.findByCode(product.getCode());

		if (produtoExistente.isPresent()) {
			throw new IllegalArgumentException("Código já registrado " + product.getCode());
		}

		return productRepository.save(product);
	}

}
