# Product Inventory Dashboard - Backend

A REST API for product inventory management built with Spring Boot 3.

## Tech Stack

- Java 17
- Spring Boot 3.2.5
- MyBatis-Plus 3.5.6
- MySQL 8.x
- Knife4j (OpenAPI 3 / Swagger)

## Prerequisites

- JDK 17+
- Maven 3.8+
- MySQL 8.x running on localhost:3306

## Database Setup

Create the database and tables by running:

```sql
CREATE DATABASE IF NOT EXISTS product_inventory DEFAULT CHARACTER SET utf8mb4;
```

The application will auto-initialize tables and seed data on first startup via `src/main/resources/db/schema.sql` and `data.sql`.

## Configuration

Edit `src/main/resources/application.yml` if your MySQL credentials differ:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/product_inventory
    username: root
    password: root
```

## Run

```bash
mvn spring-boot:run
```

The server starts on http://localhost:8080.

## API Documentation

Once running, visit: http://localhost:8080/doc.html (Knife4j UI)

## API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | /api/products | List products (paginated, filterable) |
| GET | /api/products/{id} | Get product by ID |
| POST | /api/products | Create a product |
| PUT | /api/products/{id} | Update a product |
| DELETE | /api/products/{id} | Delete a product (soft delete) |
| GET | /api/products/stats | Get inventory statistics |

### Query Parameters for GET /api/products

| Param | Type | Default | Description |
|-------|------|---------|-------------|
| name | String | - | Fuzzy match on product name |
| category | String | - | Exact match on category |
| pageNum | Integer | 1 | Page number |
| pageSize | Integer | 10 | Items per page |

### Example Requests

**Create a product:**
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Test Product","category":"Electronics","price":99.99,"stock":50,"description":"A test product"}'
```

**List products with filter:**
```bash
curl "http://localhost:8080/api/products?name=iPhone&pageNum=1&pageSize=5"
```

**Get statistics:**
```bash
curl http://localhost:8080/api/products/stats
```

### Response Format

**Product object:**
```json
{
  "id": 1,
  "name": "iPhone 15 Pro",
  "category": "手机",
  "price": 8999.00,
  "stock": 150,
  "description": "Apple iPhone 15 Pro 256GB",
  "createTime": "2024-01-01T00:00:00",
  "updateTime": "2024-01-01T00:00:00"
}
```

**Stats response:**
```json
{
  "totalProducts": 10,
  "totalStock": 1830,
  "categoryStats": [
    {"category": "手机", "count": 2, "totalStock": 350},
    {"category": "笔记本", "count": 2, "totalStock": 140}
  ]
}
```

## Project Structure

```
src/main/java/com/inventory/
├── ProductInventoryApplication.java    # Entry point
├── controller/ProductController.java   # REST endpoints
├── entity/Product.java                 # Database entity
├── mapper/ProductMapper.java           # MyBatis-Plus mapper
├── service/ProductService.java         # Service interface
├── service/impl/ProductServiceImpl.java# Service implementation
├── dto/                                # Request DTOs
│   ├── ProductCreateDTO.java
│   ├── ProductUpdateDTO.java
│   └── ProductQueryDTO.java
└── config/                             # Configuration
    ├── MybatisPlusConfig.java          # Pagination plugin
    ├── CorsConfig.java                 # CORS settings
    └── GlobalExceptionHandler.java     # Error handling
```
