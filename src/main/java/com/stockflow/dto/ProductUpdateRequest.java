package com.stockflow.dto;

import jakarta.validation.constraints.NotBlank;

public class ProductUpdateRequest {

	@NotBlank(message = "O nome do produto é obrigatório")
	private String name;
	
	private String description;	
	
	@NotBlank(message = "A unidade de medida é obrigatória")
	private String unitOfMeasure;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getUnitOfMeasure() {
		return unitOfMeasure;
	}

	public void setUnitOfMeasure(String unitOfMeasure) {
		this.unitOfMeasure = unitOfMeasure;
	}
	
	
}
