package com.ecommerce.products;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // GET all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productRepository.findAll());
    }

    // POST - add a new product
    @PostMapping
    public ResponseEntity<?> addProduct(@RequestBody Product product) {
        if (product.getName() == null || product.getName().isBlank()) {
            return ResponseEntity.badRequest().body("Product name must not be empty");
        }
        if (product.getPrice() < 0) {
            return ResponseEntity.badRequest().body("Price must not be negative");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(productRepository.save(product));
    }

    // GET /products/category/{category} - derived query
    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category) {
        List<Product> products = productRepository.findByCategory(category);
        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found in category: " + category);
        }
        return ResponseEntity.ok(products);
    }

    // GET /products/filter?min=&max= - derived query
    @GetMapping("/filter")
    public ResponseEntity<?> getByPriceRange(
            @RequestParam double min,
            @RequestParam double max) {
        if (min < 0 || max < 0 || min > max) {
            return ResponseEntity.badRequest().body("Invalid price range: min=" + min + ", max=" + max);
        }
        List<Product> products = productRepository.findByPriceBetween(min, max);
        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found in price range: " + min + " - " + max);
        }
        return ResponseEntity.ok(products);
    }

    // GET /products/sorted - JPQL: all products sorted by price ASC
    @GetMapping("/sorted")
    public ResponseEntity<List<Product>> getSortedByPrice() {
        return ResponseEntity.ok(productRepository.findAllSortedByPrice());
    }

    // GET /products/expensive/{price} - JPQL: products above given price
    @GetMapping("/expensive/{price}")
    public ResponseEntity<?> getExpensive(@PathVariable double price) {
        List<Product> products = productRepository.findExpensiveProducts(price);
        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found with price above: " + price);
        }
        return ResponseEntity.ok(products);
    }

    // GET /products/search/{category} - JPQL: category search (case-insensitive)
    @GetMapping("/search/{category}")
    public ResponseEntity<?> searchByCategory(@PathVariable String category) {
        List<Product> products = productRepository.findByCategoryJPQL(category);
        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found for category: " + category);
        }
        return ResponseEntity.ok(products);
    }
}
