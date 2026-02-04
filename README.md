# 🛒 E-Commerce Microservices Platform with AI Assistant

A modern e-commerce platform built with a microservices architecture, featuring an AI-powered chatbot assistant using Spring AI and the Model Context Protocol (MCP). The system includes a complete backend with service discovery, API gateway, authentication, and an Angular frontend.

## 📋 Table of Contents

- [Architecture Overview](#-architecture-overview)
- [Technologies Used](#-technologies-used)
- [Microservices](#-microservices)
- [Prerequisites](#-prerequisites)
- [Installation & Setup](#-installation--setup)
- [Running the Application](#-running-the-application)
- [API Endpoints](#-api-endpoints)
- [Project Structure](#-project-structure)
- [Features](#-features)

## 🏗 Architecture Overview

```
┌──────────────────────────────────────────────────────────────────────────┐
│                           FRONTEND (Angular 17)                          │
│                              Port: 4200                                  │
└────────────────────────────────┬─────────────────────────────────────────┘
                                 │
                                 ▼
┌──────────────────────────────────────────────────────────────────────────┐
│                        GATEWAY SERVICE (Spring Cloud)                    │
│                     Port: 8083 - JWT Authentication                      │
└────────────────────────────────┬─────────────────────────────────────────┘
                                 │
                                 ▼
┌──────────────────────────────────────────────────────────────────────────┐
│                     DISCOVERY SERVICE (Eureka Server)                    │
│                              Port: 8761                                  │
└────────────────────────────────┬─────────────────────────────────────────┘
                                 │
        ┌────────────────────────┼────────────────────────┐
        │                        │                        │
        ▼                        ▼                        ▼
┌───────────────┐    ┌───────────────────┐    ┌───────────────────┐
│ AUTH SERVICE  │    │  PRODUCT SERVICE  │    │   STOCK SERVICE   │
│  Port: 8080   │    │    Port: 9091     │    │    Port: 9092     │
│   (MySQL)     │    │ (MySQL + MCP)     │    │  (MySQL + MCP)    │
└───────────────┘    └─────────┬─────────┘    └─────────┬─────────┘
                               │                        │
                               │    MCP Protocol        │
                               └───────────┬────────────┘
                                           │
                                           ▼
                               ┌───────────────────────┐
                               │  AGENT IA SERVICE     │
                               │     Port: 9090        │
                               │ (Spring AI + Ollama)  │
                               └───────────────────────┘
```

## 🛠 Technologies Used

### Backend
| Technology | Version | Description |
|------------|---------|-------------|
| Java | 17/21 | Programming language |
| Spring Boot | 3.2.x - 4.0.x | Application framework |
| Spring Cloud | 2023.0.0 - 2025.x | Microservices infrastructure |
| Spring AI | 1.1.2 | AI/ML integration |
| Spring Security | - | JWT-based authentication |
| Netflix Eureka | - | Service discovery |
| Spring Cloud Gateway | - | API Gateway (WebFlux) |
| OpenFeign | - | Declarative REST client |
| Resilience4j | - | Circuit breaker |
| MySQL | - | Relational database |
| Ollama (Llama 3.2) | - | Local LLM for AI chatbot |
| MCP (Model Context Protocol) | - | AI tool orchestration |

### Frontend
| Technology | Version | Description |
|------------|---------|-------------|
| Angular | 17.3.x | Frontend framework |
| TypeScript | 5.4.x | Programming language |
| RxJS | 7.8.x | Reactive programming |
| Angular SSR | 17.3.x | Server-side rendering |

## 📦 Microservices

### 1. Discovery Service (Eureka Server)
- **Port:** 8761
- **Description:** Service registry for all microservices
- Manages service registration and discovery

### 2. Gateway Service
- **Port:** 8083
- **Description:** API Gateway with JWT authentication
- Routes requests to appropriate microservices
- Handles security and CORS

### 3. Auth Service
- **Port:** 8080
- **Database:** `auth_db2029`
- **Description:** User authentication and authorization
- JWT token generation and validation
- User management with roles

### 4. Product Service
- **Port:** 9091
- **Database:** `product_db2028`
- **Description:** Product catalog management
- Exposes MCP tools for AI integration:
  - `getAllProducts` - List all products
  - `getProductByName` - Get product by name
  - `getProductPrice` - Get product price

### 5. Stock Service
- **Port:** 9092
- **Database:** `stock_db2028`
- **Description:** Inventory management
- Inter-service communication with Product Service via OpenFeign
- Exposes MCP tools for AI integration:
  - `checkStock` - Check product availability
  - `getOutOfStockProducts` - List out-of-stock items

### 6. Agent IA Service
- **Port:** 9090
- **Description:** AI-powered chatbot assistant
- Uses Ollama with Llama 3.2 model
- Connects to Product and Stock services via MCP protocol
- Provides intelligent product and stock information

## ⚙ Prerequisites

- **Java 17** or higher
- **Maven 3.8+**
- **Node.js 18+** and npm
- **MySQL 8.0+** (running on port 3307)
- **Ollama** with Llama 3.2 model installed

### Database Setup

Create the following databases or let JPA create them automatically:
```sql
CREATE DATABASE IF NOT EXISTS auth_db2029;
CREATE DATABASE IF NOT EXISTS product_db2028;
CREATE DATABASE IF NOT EXISTS stock_db2028;
```

### Ollama Setup
```bash
# Install Ollama (Windows/Mac/Linux)
# Then pull the Llama 3.2 model
ollama pull llama3.2
```

## 🚀 Installation & Setup

### Clone the repository
```bash
git clone <repository-url>
cd projet1
```

### Build all microservices
```bash
mvn clean install
```

### Install Frontend dependencies
```bash
cd frontend/frontend
npm install
```

## ▶ Running the Application

### Start services in the following order:

#### 1. Start Discovery Service (first)
```bash
cd discovery-service
mvn spring-boot:run
```
Wait until Eureka is ready at http://localhost:8761

#### 2. Start Auth Service
```bash
cd auth-service
mvn spring-boot:run
```

#### 3. Start Product Service
```bash
cd product-service
mvn spring-boot:run
```

#### 4. Start Stock Service
```bash
cd stock-service
mvn spring-boot:run
```

#### 5. Start Agent IA Service
```bash
cd agent-ia-service
mvn spring-boot:run
```

#### 6. Start Gateway Service
```bash
cd gateway-service
mvn spring-boot:run
```

#### 7. Start Frontend
```bash
cd frontend/frontend
npm start
```

### Access the application:
| Service | URL |
|---------|-----|
| Frontend | http://localhost:4200 |
| Eureka Dashboard | http://localhost:8761 |
| Gateway API | http://localhost:8083 |

## 📡 API Endpoints

### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/login` | User login (returns JWT) |

### Products (via Gateway)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/products` | Get all products |
| GET | `/api/products/{name}` | Get product by name |
| POST | `/api/products/create` | Create new product |
| DELETE | `/api/products/delete` | Delete product |

### Stock (via Gateway)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/stock` | Get all stock items |
| GET | `/api/stock/check?name={name}` | Check stock availability |
| GET | `/api/stock/out` | Get out-of-stock products |
| POST | `/api/stock/add` | Add stock item |
| DELETE | `/api/stock/delete` | Delete stock item |

### AI Chat (via Gateway)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/ask?message={message}` | Chat with AI assistant |

## 📁 Project Structure

```
projet1/
├── pom.xml                          # Parent POM (multi-module)
├── discovery-service/               # Eureka Server
│   ├── src/main/java/
│   └── src/main/resources/
├── gateway-service/                 # API Gateway
│   ├── src/main/java/.../security/  # JWT filters & config
│   └── src/main/resources/
├── auth-service/                    # Authentication Service
│   ├── src/main/java/.../controller/
│   ├── src/main/java/.../entities/  # AppUser, Role
│   ├── src/main/java/.../security/  # JWT Service
│   └── src/main/java/.../Repository/
├── product-service/                 # Product Catalog
│   ├── src/main/java/.../controller/
│   ├── src/main/java/.../entities/  # Product
│   ├── src/main/java/.../service/
│   └── src/main/java/.../tools/     # MCP Tools
├── stock-service/                   # Inventory Management
│   ├── src/main/java/.../controller/
│   ├── src/main/java/.../entities/  # StockItem
│   ├── src/main/java/.../client/    # OpenFeign clients
│   ├── src/main/java/.../service/
│   └── src/main/java/.../tools/     # MCP Tools
├── agent-ia-service/                # AI Chatbot
│   ├── src/main/java/.../controller/# ChatController
│   ├── src/main/java/.../config/    # AI configuration
│   └── src/main/java/.../dto/
└── frontend/frontend/               # Angular Application
    ├── src/app/
    │   ├── pages/                   # login, chat, admin
    │   ├── products/                # product components
    │   ├── stock/                   # stock components
    │   └── services/                # auth, chat services
    ├── angular.json
    └── package.json
```

## ✨ Features

### 🔐 Authentication & Security
- JWT-based authentication
- Role-based access control
- Secure API Gateway routing

### 📦 Product Management
- Full CRUD operations for products
- Product catalog with name, price, and description

### 📊 Stock Management
- Real-time inventory tracking
- Out-of-stock alerts
- Stock availability checking

### 🤖 AI-Powered Assistant
- Natural language queries about products and stock
- Powered by Llama 3.2 (via Ollama)
- Uses MCP (Model Context Protocol) for tool orchestration
- Real-time streaming responses

### 🔄 Microservices Features
- Service discovery with Eureka
- Load balancing
- Circuit breaker pattern (Resilience4j)
- Inter-service communication with OpenFeign

## 🔧 Configuration

### Default Ports Summary
| Service | Port |
|---------|------|
| Discovery Service | 8761 |
| Auth Service | 8080 |
| Gateway Service | 8083 |
| Product Service | 9091 |
| Stock Service | 9092 |
| Agent IA Service | 9090 |
| Frontend | 4200 |
| MySQL | 3307 |

### Environment Variables
You can override the following in `application.properties`:

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3307/your_db
spring.datasource.username=root
spring.datasource.password=root

# JWT Secret
spring.app.secretkey=your_secret_key

# Eureka
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/

# Ollama Model
spring.ai.ollama.chat.options.model=llama3.2
```

## 📝 License

This project is for educational purposes.

## 👥 Authors

- **Poly Team** - Initial development

---

**Note:** Make sure all services are running before accessing the frontend. The AI chatbot requires Ollama to be running with the Llama 3.2 model loaded.
