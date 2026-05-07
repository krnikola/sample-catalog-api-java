# Sample Catalog API (Java)

Sample Catalog API is a sample Spring Boot backend application for managing product categories and products.

The project demonstrates a simple layered REST API with:
- Spring Boot
- Spring Data JPA
- H2 database
- pagination and sorting
- request validation
- global exception handling

## Features

### Categories
- create category
- get all categories

### Products
- create product
- get all products
- get product by id
- pagination support
- sorting support

### Validation and error handling
- validation for invalid product input
- custom not found handling for missing category references
- global exception response format

## Tech Stack

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Lombok

## Project Structure

The application follows a simple layered structure:

- `controller` - REST controllers and HTTP endpoints
- `service` - business logic
- `repository` - data access layer
- `entity` - JPA entities
- `exception` - custom exceptions and global exception handling

## Data Model

### Category
- `id`
- `name`

### Product
- `id`
- `name`
- `description`
- `price`
- `stock`
- `category`

A product belongs to one category.

## Running the Project

### Prerequisites
- Java 21
- Maven wrapper included in the project

### Start the application

On Windows PowerShell:

`.\mvnw.cmd spring-boot:run`

The API runs on:

`http://localhost:8080`

## Database

The project uses an H2 file-based database so data is preserved between restarts.

Current configuration:

`spring.datasource.url=jdbc:h2:file:./data/samplecatalogdb`

## Example Endpoints

### Categories

Get all categories:

`GET /api/categories`

Create category:

`POST /api/categories`

Example body:

`{ "name": "Electronics" }`

### Products

Get all products:

`GET /api/products`

Get product by id:

`GET /api/products/{id}`

Create product:

`POST /api/products`

Example body:

`{ "name": "Laptop", "description": "Business laptop", "price": 1299.99, "stock": 10, "category": { "id": 1 } }`

Get paged and sorted products:

`GET /api/products?page=0&size=2&sortBy=price&sortDir=desc`

## Validation

Product creation includes validation such as:
- name must not be blank
- price must not be null
- price must be greater than or equal to 0
- stock must be greater than or equal to 0

## Error Handling

The application uses global exception handling for:
- validation errors
- missing resources such as invalid category id
- generic server errors

Example not found response:

`{ "error": "Not Found", "message": "Category not found with id: 999", "status": 404, "timestamp": "2026-05-06T14:57:53.1123123", "validationErrors": null }`

## Notes

- This project is intentionally kept small and focused as a portfolio sample.
- It demonstrates backend fundamentals rather than full production readiness.
- Swagger/OpenAPI was not included in the final version due to compatibility issues in the current Spring Boot 4 setup.

## Possible Future Improvements

- update and delete endpoints
- DTO-based request/response models
- automated tests
- filtering by category or name
- Swagger/OpenAPI integration
- Docker support
