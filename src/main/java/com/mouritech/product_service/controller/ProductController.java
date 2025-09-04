package com.mouritech.product_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.mouritech.product_service.dto.ProductRequestDTO;
import com.mouritech.product_service.dto.ProductResponseDTO;
import com.mouritech.product_service.service.ProductService;

import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;

@Validated
@RestController
@RequestMapping("/api/products")
public class ProductController {

	private final ProductService productService;

	@Autowired
	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@PostMapping
	public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO request) {
		ProductResponseDTO created = productService.createProduct(request);
		return ResponseEntity.created(URI.create("/api/products/" + created.getId())).body(created);
	}

	@GetMapping("/name")
	public ResponseEntity<List<ProductResponseDTO>> getAll(
			@RequestParam(value = "name", required = false) String name) {
		return ResponseEntity.ok(productService.getByProductsName(name));
	}
	@GetMapping
	public ResponseEntity<List<ProductResponseDTO>> getAllProduct(){
		return ResponseEntity.ok(productService.getAllProducts());
	}

	@GetMapping("/{id}")
	public ResponseEntity<ProductResponseDTO> getById(@PathVariable Long id) {
		return ResponseEntity.ok(productService.getProductById(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ProductResponseDTO> update(@PathVariable Long id,
			@Valid @RequestBody ProductRequestDTO request) {
		return ResponseEntity.ok(productService.updateProduct(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		productService.deleteProduct(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	 @GetMapping("/search")
	    public ResponseEntity<List<ProductResponseDTO>> search(
	            @RequestParam(required = false) String category,
	            @RequestParam(required = false) BigDecimal minPrice,
	            @RequestParam(required = false) BigDecimal maxPrice,
	            @RequestParam(required = false) Boolean available
	    ) {
	        return ResponseEntity.ok(
	                productService.searchProducts(category, minPrice, maxPrice, available)
	        );
	    }

	    public static class StockUpdateRequest {
	        private Integer quantity;
	        public Integer getQuantity() { return quantity; }
	        public void setQuantity(Integer quantity) { this.quantity = quantity; }
	    }

	    @PatchMapping("/{id}/stock")
	    public ResponseEntity<ProductResponseDTO> updateStock(@PathVariable Long id,
	                                                          @RequestBody StockUpdateRequest body) {
	        return ResponseEntity.ok(productService.updateStock(id, body.getQuantity()));
	    }

	    @PostMapping("/bulk")
	    public ResponseEntity<List<ProductResponseDTO>> bulkCreate(
	            @RequestBody List<@Valid ProductRequestDTO> requests) {
	        return ResponseEntity.ok(productService.bulkCreate(requests));
	    }
}
