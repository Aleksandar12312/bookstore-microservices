# Bookstore Microservices Application (`ProjekatRZKf`)

A Spring Boot & Spring Cloud microservices application for an online bookstore. It uses Netflix Eureka for service discovery, Spring Cloud Config for centralized configuration, Spring Cloud Gateway with JWT security as the API entry point, OpenFeign for inter-service communication, Resilience4j for rate limiting, and MySQL for per-service persistence.

**Tech Stack:** Java 21 · Spring Boot 4.0.3 · Spring Cloud 2025.1.0 · Spring Security (JWT) · OpenFeign · Resilience4j · MySQL

---

## Architecture Overview

| Component | Port | Database | Role |
| :--- | :--- | :--- | :--- |
| `naming-server` | `8761` | — | Service Discovery (Eureka Server) |
| `config-server` | `8888` | — | Centralized Configuration Server |
| `api-gateway` | `8765` | — | API Gateway & JWT Authentication |
| `inventory-service` | `8000` | `rzk_inventory` | Stock, Publishers & Suppliers |
| `catalog-service` | `8001` | `rzk_catalog` | Books & Authors Catalog |
| `cart-service` | `8002` | `rzk_cart` | Shopping Carts & Cart Items |
| `order-service` | `8003` | `rzk_order` | Order Processing & Status Tracking |
| `user-service` | `8004` | `rzk_user` | Users, Roles, Addresses & Auth |

---

## Infrastructure & Configuration

### `naming-server` (Port `8761`)
Netflix Eureka service registry. All business microservices and the API Gateway register here so they can discover and communicate with each other by service name without hardcoded hostnames.

### `config-server` (Port `8888`)
Spring Cloud Config Server that serves externalized configuration properties to all business microservices at startup from the Git-backed `config-repo` directory.

### `config-repo`
Centralized configuration repository containing `.properties` files (`user-service.properties`, `catalog-service.properties`, `inventory-service.properties`, `cart-service.properties`, `order-service.properties`) with MySQL datasource and Hibernate/HikariCP settings.

### `api-gateway` (Port `8765`)
Spring Cloud Gateway (WebFlux) acting as the single entry point for external clients:
- **Security:** Validates JWT tokens on incoming requests via `JwtAuthenticationFilter` and `SecurityConfig` (permits `/USER-SERVICE/auth/**` publicly while requiring authentication for all other routes).
- **Routing:** Uses Eureka load-balanced URIs (`lb://...`) and path rewrites to forward requests to downstream services (e.g., `/INVENTORY-SERVICE/home` → `/book`, `/USER-SERVICE/users` → `/user`, `/CATALOG-SERVICE/writers` → `/author`, `/CART-SERVICE/shopping-cart` → `/cart`, `/ORDER-SERVICE/orders` → `/order`).

---

## Business Microservices

### `user-service` (Port `8004`)
Handles user management and authentication:
- **Authentication (`/auth`):** User registration, login, and JWT token generation.
- **Users, Roles & Addresses (`/user`):** CRUD operations for users, role management (`/user/roles`), and user address retrieval (`/user/{userId}/address`).
- **Inter-service communication:** Uses OpenFeign (`CartProxy`) to trigger shopping cart creation in `cart-service`.

### `catalog-service` (Port `8001`)
Manages the bookstore's literary catalog:
- **Books (`/book`):** Create, retrieve, search by name, and delete books, as well as associate books with authors.
- **Authors (`/author`):** Create, retrieve, and delete authors, and manage author-book relationships.
- **Inter-service communication:** Uses OpenFeign (`InventoryProxy`) to fetch stock/inventory details from `inventory-service` and expose combined book data (`/book/full/{id}`).

### `inventory-service` (Port `8000`)
Tracks physical inventory and supply chain entities:
- **Book Inventory (`/book`):** Manages book stock entries with Resilience4j rate limiting.
- **Publishers (`/publisher`):** CRUD operations for book publishers.
- **Suppliers (`/supplier`):** CRUD operations for suppliers and linking books to suppliers (`/supplier/{supplierId}/books/{bookId}`).
- **Inter-service communication:** Uses OpenFeign (`CatalogProxy`) to query book and author data from `catalog-service`.

### `cart-service` (Port `8002`)
Manages customer shopping carts:
- **Carts & Items (`/cart`):** Create carts (including per-user cart creation with Resilience4j rate limiting), view cart contents, and add or remove book items (`/cart/{cartId}/items/{bookId}`).
- **Inter-service communication:** Uses OpenFeign (`InventoryProxy`, `UserProxy`) to verify book details from `inventory-service` and user details from `user-service`.

### `order-service` (Port `8003`)
Handles order creation and lifecycle management:
- **Orders (`/order`):** Creates orders for a user (`/order/create/{userId}` with Resilience4j rate limiting), retrieves/updates/deletes orders, and updates order status (`PATCH /order/{id}/status`).
- **Inter-service communication:** Uses OpenFeign (`CartProxy`, `UserProxy`) to fetch the user's cart items from `cart-service` and delivery address from `user-service` when placing an order.
