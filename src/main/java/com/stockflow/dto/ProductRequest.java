package com.stockflow.dto;

import jakarta.validation.constraints.NotBlank;

public class ProductRequest {

	@NotBlank(message = "O código do produto é obrigatório")
	private String code;
	@NotBlank(message = "O nome do produto é obrigatório")
	private String name;
	private String description;
	@NotBlank(message = "A unidade de medida é obrigatória")
	private String unitOfMeasure;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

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
