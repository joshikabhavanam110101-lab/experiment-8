# Experiment 8 - E-Commerce Product Search Module

A Spring Boot REST API for product search using Spring Data JPA — derived query methods and JPQL queries.

## Tech Stack
- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 In-Memory Database
- Maven

## Run the Application
```bash
mvn spring-boot:run
```
Server starts at `http://localhost:8080`

H2 Console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:productdb`
- Username: `sa` | Password: *(empty)*

---

## Project Structure
```
src/main/java/com/ecommerce/products/
├── ProductsApplication.java   ← Entry point
├── Product.java               ← JPA Entity
├── ProductRepository.java     ← Derived queries + JPQL @Query
├── ProductController.java     ← REST endpoints
└── DataLoader.java            ← Sample data on startup
```

---

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/products` | Get all products |
| POST | `/products` | Add a new product |
| GET | `/products/category/{category}` | Filter by category (derived query) |
| GET | `/products/filter?min=&max=` | Filter by price range (derived query) |
| GET | `/products/sorted` | All products sorted by price ASC (JPQL) |
| GET | `/products/expensive/{price}` | Products above a price (JPQL) |
| GET | `/products/search/{category}` | Category search case-insensitive (JPQL) |

---

## Sample Product Data (Auto-loaded on startup)

| Name | Category | Price (₹) |
|------|----------|-----------|
| iPhone 15 | Electronics | 79,999 |
| Samsung Galaxy S23 | Electronics | 69,999 |
| Sony Headphones | Electronics | 4,999 |
| Nike Running Shoes | Footwear | 5,999 |
| Adidas Sneakers | Footwear | 3,999 |
| Puma Sports Shoes | Footwear | 2,999 |
| Levi's Jeans | Clothing | 2,499 |
| H&M T-Shirt | Clothing | 799 |
| Zara Jacket | Clothing | 4,599 |
| Prestige Mixer | Appliances | 3,499 |
| Philips Air Fryer | Appliances | 8,999 |
| LG Washing Machine | Appliances | 35,000 |

---

## Postman Test Cases

### Valid Cases
| Test | Method | URL | Expected |
|------|--------|-----|----------|
| Get all products | GET | `/products` | 200 OK |
| Add product | POST | `/products` | 201 CREATED |
| Category - Electronics | GET | `/products/category/Electronics` | 200 OK |
| Category - Footwear | GET | `/products/category/Footwear` | 200 OK |
| Price range 1000-5000 | GET | `/products/filter?min=1000&max=5000` | 200 OK |
| Price range 50000-80000 | GET | `/products/filter?min=50000&max=80000` | 200 OK |
| Sorted by price | GET | `/products/sorted` | 200 OK |
| Expensive above 10000 | GET | `/products/expensive/10000` | 200 OK |
| JPQL category search | GET | `/products/search/clothing` | 200 OK |

### Invalid / Edge Cases
| Test | Method | URL | Expected |
|------|--------|-----|----------|
| Unknown category | GET | `/products/category/Toys` | 404 NOT_FOUND |
| Empty price range | GET | `/products/filter?min=90000&max=100000` | 404 NOT_FOUND |
| Invalid range (min > max) | GET | `/products/filter?min=5000&max=1000` | 400 BAD_REQUEST |
| No expensive products | GET | `/products/expensive/100000` | 404 NOT_FOUND |
| Add product - empty name | POST | `/products` | 400 BAD_REQUEST |
| Add product - negative price | POST | `/products` | 400 BAD_REQUEST |

### POST Body Example
```json
{
  "name": "Dell Laptop",
  "category": "Electronics",
  "price": 55000.0
}
```
