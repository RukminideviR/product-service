package com.mouritech.product_service.service;

import java.math.BigDecimal;
import java.util.List;

import com.mouritech.product_service.dto.ProductRequestDTO;
import com.mouritech.product_service.dto.ProductResponseDTO;

public interface ProductService {
	ProductResponseDTO createProduct(ProductRequestDTO request);

	ProductResponseDTO getProductById(Long id);

	List<ProductResponseDTO> getByProductsName(String nameFilter);
    List<ProductResponseDTO> getAllProducts();

	ProductResponseDTO updateProduct(Long id, ProductRequestDTO request);

	void deleteProduct(Long id);

	List<ProductResponseDTO> searchProducts(String category, BigDecimal minPrice, BigDecimal maxPrice,
			Boolean available);

	ProductResponseDTO updateStock(Long id, Integer quantity);

	List<ProductResponseDTO> bulkCreate(List<ProductRequestDTO> requests);
}
