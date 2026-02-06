# Microservices Communication avec RestTemplate

Démonstration de communication entre 2 microservices Spring Boot.

## Architecture

- **Product-Service** (port 8080) : Gère les produits
- **Order-Service** (port 8081) : Gère les commandes et appelle Product-Service via RestTemplate

## Technologies

- Java 17
- Spring Boot 3.x
- Spring Data JPA
- H2 Database
- RestTemplate
- Maven

## Installation
```bash
# Build Product-Service
cd product-service
mvn clean install

# Build Order-Service
cd ../order-service
mvn clean install
```

## Lancement

1. Lancer `ProductServiceApplication` (port 8080)
2. Lancer `OrderServiceApplication` (port 8081)

## Test des endpoints

**Product-Service :**
```
GET http://localhost:8080/product-service/products/1
```

**Order-Service (avec communication RestTemplate) :**
```
GET http://localhost:8081/order-service/orders/1
```

## Configuration

### Product-Service
```properties
server.port=8080
server.servlet.context-path=/product-service
spring.datasource.url=jdbc:h2:mem:productdb
```

### Order-Service
```properties
server.port=8081
server.servlet.context-path=/order-service
spring.datasource.url=jdbc:h2:mem:orderdb
```

## Communication RestTemplate

Le code clé dans `OrderService.java` :
```java
ProductResponse productResponse = restTemplate.getForObject(
    "http://localhost:8080/product-service/products/{productId}",
    ProductResponse.class,
    order.getProductId()
);
```

## Structure
```
microservices-demo/
├── product-service/
│   ├── src/main/java/.../
│   │   ├── controller/
│   │   ├── entity/
│   │   ├── repository/
│   │   ├── service/
│   │   └── response/
│   └── pom.xml
└── order-service/
    ├── src/main/java/.../
    │   ├── config/          ← Bean RestTemplate
    │   ├── controller/
    │   ├── entity/
    │   ├── repository/
    │   ├── service/         ← Utilise RestTemplate
    │   └── response/
    └── pom.xml
```

## Auteur

Projet de démonstration technique.