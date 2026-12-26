package com.stockflow.service;

import java.util.Optional;

import org.springframework.stereotype.Service;
import java.util.List;


import com.stockflow.dto.ProductUpdateRequest;
import com.stockflow.entity.Product;
import com.stockflow.repository.ProductRepository;
import com.stockflow.exception.ProductNotFoundException;

@Service
public class ProductService {

	private final ProductRepository productRepository;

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

	public List<Product> findAll() {
		List<Product> procurartodos = productRepository.findAll();
		
	
		return procurartodos;
	}
	
	public Product findById(Long id) {
		Optional<Product> procurarPorId = productRepository.findById(id);
		
	
	return procurarPorId.orElseThrow(() -> 
		new ProductNotFoundException("Produto não encontrado com ID: " + id));
		
	 
	}
	
	
	public Product update(Long id, ProductUpdateRequest request) {

	    Product product = findById(id);

	    product.setName(request.getName());
	    product.setDescription(request.getDescription());
	    product.setUnitOfMeasure(request.getUnitOfMeasure());

	    return productRepository.save(product);
	}
	
	public Product deactivate(Long id) {
		
		Product product = findById(id);
		
		product.deactivate();
		
		return productRepository.save(product);
		
	}
	
	public Product activate(Long id) {
		Product product = findById(id);
		
		product.activate();
		return productRepository.save(product);
	}
}
