package com.mphasis.repository;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mphasis.domain.Product;

@Repository(value = "productRepository")
@Scope(value = "singleton")
public interface ProductRepository extends JpaRepository<Product, Long>{

	List<Product> findByName(String name);
	List<Product> findByBrand(String brand);
	List<Product> findByPrice(double price);
	List<Product> findByBrandAndPrice(String brand , double price);

}
