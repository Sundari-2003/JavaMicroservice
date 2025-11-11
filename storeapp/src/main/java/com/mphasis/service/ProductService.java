package com.mphasis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.mphasis.domain.Product;
import com.mphasis.repository.ProductRepository;

@Service(value = "productService")
@Scope(value = "singleton")
public class ProductService implements IProductService {
	
	@Autowired
	@Qualifier(value = "productRepository")
	private ProductRepository productRepository;

	@Override
	public Product addProduct(Product product) {
		// TODO Auto-generated method stub
		return productRepository.save(product);
	}

	@Override
	public Product updateProduct(Product product) {
		// TODO Auto-generated method stub
		return productRepository.save(product);
	}

	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return productRepository.findAll();
	}

	@Override
	public Product getProductById(Long Id) {
		// TODO Auto-generated method stub
		return productRepository.findById(Id).get();
	}

	@Override
	public void deleteProductById(Long Id) {
		// TODO Auto-generated method stub
		 productRepository.deleteById(Id);
	}

	@Override
	public List<Product> findByName(String name) {
		// TODO Auto-generated method stub
		return productRepository.findByName(name);
	}

	@Override
	public List<Product> findByBrand(String brand) {
		// TODO Auto-generated method stub
		return productRepository.findByBrand(brand);
	}

	@Override
	public List<Product> findByPrice(double price) {
		// TODO Auto-generated method stub
		return productRepository.findByPrice(price);
	}
}
