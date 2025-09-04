package com.mouritech.product_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mouritech.product_service.entity.Product;

import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
	List<Product> findByNameContainingIgnoreCase(String name);
	 @Query("""
		        SELECT p FROM Product p
		        WHERE (:category IS NULL OR LOWER(p.category) = LOWER(:category))
		          AND (:minPrice IS NULL OR p.price >= :minPrice)
		          AND (:maxPrice IS NULL OR p.price <= :maxPrice)
		          AND (:available IS NULL 
		               OR (:available = TRUE AND p.quantity > 0) 
		               OR (:available = FALSE AND p.quantity = 0))
		        """)
		    List<Product> search(
		            @Param("category") String category,
		            @Param("minPrice") BigDecimal minPrice,
		            @Param("maxPrice") BigDecimal maxPrice,
		            @Param("available") Boolean available
		    );

		    @Modifying
		    @Transactional
		    @Query("UPDATE Product p SET p.quantity = :quantity WHERE p.id = :id")
		    int updateStock(@Param("id") Long id, @Param("quantity") Integer quantity);
}
