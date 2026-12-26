package com.stockflow.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.stockflow.dto.ProductRequest;
import com.stockflow.dto.ProductUpdateRequest;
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

	// Método para criar um material.
	// Recebe os dados JSON da requisição, convertidos pelo Spring
	// em um objeto ProductRequest (DTO), e utiliza essas informações
	// para construir uma entidade Product.
	@PostMapping

	public ResponseEntity<Product> create(@Valid @RequestBody ProductRequest request) {

		Product product = new Product(request.getCode(), request.getName(), request.getDescription(),
				request.getUnitOfMeasure());

		return ResponseEntity.status(HttpStatus.CREATED).body(productService.save(product));
	}
	
	// Método para listar todos os materiais.
	@GetMapping
	public ResponseEntity<List<Product>> find(){
		
		List<Product> findItems = productService.findAll();
		
		return ResponseEntity.status(HttpStatus.OK).body(findItems);
	}
	

	// Método para buscar um material pelo ID.
	@GetMapping("/{id}")
	
	public ResponseEntity<Product> findById(@PathVariable Long id){
		
		Product findById = productService.findById(id);
		
		return ResponseEntity.status(HttpStatus.OK).body(findById);
		
	}
	
	//Método para alterar um material
	@PutMapping("/{id}")
	public ResponseEntity<Product> update(@PathVariable Long id, @Valid @RequestBody ProductUpdateRequest request){
		
		Product updateProduct = productService.update(id, request);
		
		return ResponseEntity.status(HttpStatus.OK).body(updateProduct);
	}
	
	
	//Método para desativar um material
	@PatchMapping("/{id}/deactivate")
	public ResponseEntity<Product> deactivate(@PathVariable Long id){
		
		Product deactivated = productService.deactivate(id);
		
		return ResponseEntity.ok(deactivated);
	}
	
	//Método para  ativar um material
	@PatchMapping("/{id}/activate")
	public ResponseEntity<Product> activate(@PathVariable Long id){
		
		Product activated = productService.activate(id);
		
		return ResponseEntity.ok(activated);
		
	}
	
}
