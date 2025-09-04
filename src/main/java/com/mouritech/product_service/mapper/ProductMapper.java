package com.mouritech.product_service.mapper;

import com.mouritech.product_service.dto.ProductRequestDTO;
import com.mouritech.product_service.dto.ProductResponseDTO;
import com.mouritech.product_service.entity.Product;

public class ProductMapper {

	public static Product toEntity(ProductRequestDTO dto) {
		if (dto == null)
			return null;
		Product p = new Product();
		p.setName(dto.getName());
		p.setDescription(dto.getDescription());
		p.setPrice(dto.getPrice());
		p.setQuantity(dto.getQuantity());
		p.setCategory(dto.getCategory());
		return p;
	}

	public static ProductResponseDTO toDTO(Product p) {
		if (p == null)
			return null;
		ProductResponseDTO dto = new ProductResponseDTO();
		dto.setId(p.getId());
		dto.setName(p.getName());
		dto.setDescription(p.getDescription());
		dto.setPrice(p.getPrice());
		dto.setQuantity(p.getQuantity());
		dto.setCategory(p.getCategory());
		dto.setCreatedAt(p.getCreatedAt());
		dto.setUpdatedAt(p.getUpdatedAt());
		return dto;
	}
}
