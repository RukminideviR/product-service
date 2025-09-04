package com.mouritech.product_service.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mouritech.product_service.dto.ProductRequestDTO;
import com.mouritech.product_service.dto.ProductResponseDTO;
import com.mouritech.product_service.entity.Product;
import com.mouritech.product_service.exception.ResourceNotFoundException;
import com.mouritech.product_service.mapper.ProductMapper;
import com.mouritech.product_service.repository.ProductRepository;
import com.mouritech.product_service.service.ProductService;

import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepository;

	@Autowired
	public ProductServiceImpl(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	@Override
	public ProductResponseDTO createProduct(ProductRequestDTO request) {
		Product p = ProductMapper.toEntity(request);
		Product saved = productRepository.save(p);
		return ProductMapper.toDTO(saved);
	}

	@Override
	public ProductResponseDTO getProductById(Long id) {
		Product p = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
		return ProductMapper.toDTO(p);
	}

	@Override
	public List<ProductResponseDTO> getAllProducts() {
	    List<Product> products = productRepository.findAll();
	    return products.stream()
	            .map(ProductMapper::toDTO)
	            .collect(Collectors.toList());
	}

	@Override
	public List<ProductResponseDTO> getByProductsName(String nameFilter) {
		List<Product> list;
		if (nameFilter == null || nameFilter.trim().isEmpty()) {
			list = productRepository.findAll();
		} else {
			list = productRepository.findByNameContainingIgnoreCase(nameFilter);
		}
		return list.stream().map(ProductMapper::toDTO).collect(Collectors.toList());
	}

	@Override
	public ProductResponseDTO updateProduct(Long id, ProductRequestDTO request) {
		Product existing = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

		existing.setName(request.getName());
		existing.setDescription(request.getDescription());
		existing.setPrice(request.getPrice());
		existing.setQuantity(request.getQuantity());
		existing.setCategory(request.getCategory());
		Product saved = productRepository.save(existing);
		return ProductMapper.toDTO(saved);
	}

	@Override
	public void deleteProduct(Long id) {
		Product existing = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
		productRepository.delete(existing);
	}
	 @Override
	    public List<ProductResponseDTO> searchProducts(String category,
	                                                   BigDecimal minPrice,
	                                                   BigDecimal maxPrice,
	                                                   Boolean available) {
	        return productRepository.search(category, minPrice, maxPrice, available)
	                .stream()
	                .map(ProductMapper::toDTO)
	                .collect(Collectors.toList());
	    }

	    @Override
	    @Transactional
	    public ProductResponseDTO updateStock(Long id, Integer quantity) {
	        if (quantity == null || quantity < 0) {
	            throw new IllegalArgumentException("Quantity must be >= 0");
	        }
	        Product existing = productRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

	        int rows = productRepository.updateStock(id, quantity);
	        if (rows == 0) {
	            throw new ResourceNotFoundException("Product not found with id: " + id);
	        }
	        existing.setQuantity(quantity);
	        return ProductMapper.toDTO(existing);
	    }

	    @Override
	    @Transactional
	    public List<ProductResponseDTO> bulkCreate(List<ProductRequestDTO> requests) {
	        if (requests == null || requests.isEmpty()) {
	            throw new IllegalArgumentException("Request list cannot be empty");
	        }
	        List<Product> toSave = requests.stream()
	                .map(ProductMapper::toEntity)
	                .collect(Collectors.toList());

	        List<Product> saved = productRepository.saveAll(toSave);
	        return saved.stream().map(ProductMapper::toDTO).collect(Collectors.toList());
	    }
	    
}