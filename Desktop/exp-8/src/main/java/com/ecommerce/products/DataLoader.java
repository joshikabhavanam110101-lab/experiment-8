package com.ecommerce.products;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataLoader(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        productRepository.save(new Product("iPhone 15", "Electronics", 79999.0));
        productRepository.save(new Product("Samsung Galaxy S23", "Electronics", 69999.0));
        productRepository.save(new Product("Sony Headphones", "Electronics", 4999.0));
        productRepository.save(new Product("Nike Running Shoes", "Footwear", 5999.0));
        productRepository.save(new Product("Adidas Sneakers", "Footwear", 3999.0));
        productRepository.save(new Product("Puma Sports Shoes", "Footwear", 2999.0));
        productRepository.save(new Product("Levi's Jeans", "Clothing", 2499.0));
        productRepository.save(new Product("H&M T-Shirt", "Clothing", 799.0));
        productRepository.save(new Product("Zara Jacket", "Clothing", 4599.0));
        productRepository.save(new Product("Prestige Mixer", "Appliances", 3499.0));
        productRepository.save(new Product("Philips Air Fryer", "Appliances", 8999.0));
        productRepository.save(new Product("LG Washing Machine", "Appliances", 35000.0));
        System.out.println("Sample products loaded successfully.");
    }
}
