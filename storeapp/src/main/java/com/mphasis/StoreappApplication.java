package com.mphasis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import com.mphasis.domain.Product;
import com.mphasis.repository.ProductRepository;

@EnableDiscoveryClient
@SpringBootApplication
public class StoreappApplication implements CommandLineRunner {

	
	@Autowired
	@Qualifier(value = "productRepository")
	private ProductRepository productRepository;
	public static void main(String[] args) {
		SpringApplication.run(StoreappApplication.class, args);
	}
	@Override
	public void run(String... args) throws Exception {
		productRepository.save(new Product(null , "TV" , "LG" , 74834.0));
		productRepository.save(new Product(null , "Monitor" , "Dell" , 240000.0));
		productRepository.save(new Product(null , "Headset" , "Samsung" , 174834.0));
		productRepository.save(new Product(null , "Mobile" , "Oneplus" , 274834.0));
	
		
		
	}

}
