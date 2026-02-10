# Item Manager REST API

A simple Java Spring Boot backend application that provides a RESTful API for managing items (e.g., e-commerce products like on Flipkart).

## Features
- Add a new item (POST)
- Get an item by ID (GET)
- In-memory storage using ArrayList (data resets on application restart)
- Basic input validation (name and description are required and cannot be empty)

## Technologies
- Java 17
- Spring Boot 4.0.2
- Spring Web (for REST APIs)
- Maven

## How to Run Locally
1. Prerequisites: JDK 17+, Maven installed
2. Clone or unzip the project
3. Open the project in IntelliJ IDEA (recommended) or any IDE
4. Run the main class: `ItemManagerApplication.java`  
   (or from terminal: `mvn spring-boot:run`)
5. The server starts at: **http://localhost:8080**

**Note**: Visiting http://localhost:8080 directly shows Spring Boot's default "Whitelabel Error Page" — this is normal because no endpoint is mapped to the root path. Use the API endpoints below.

**Live Hosted URL** (test without running locally):  
[https://item-manager-686w.onrender.com](https://item-manager-686w.onrender.com)

## API Endpoints

**Base URL**: [https://item-manager-686w.onrender.com](https://item-manager-686w.onrender.com)


### POST /api/items
Add a new item.

**Example URL**: POST: https://item-manager-686w.onrender.com/api/items

**Request Body** (JSON):
```json
{
  "name": "Wireless Earbuds",
  "description": "Noise-cancelling, 20-hour battery life",
  "price": 2499.99
}
```

**Success Response** (201 Created):
```json
{
  "id": 1,
  "name": "Wireless Earbuds",
  "description": "Noise-cancelling, 20-hour battery life",
  "price": 2499.99
}
```

**Error Response** (400 Bad Request):  
If `name` or `description` is missing or empty.  
(Empty response body, status 400)

### GET /api/items/{id}
Retrieve an item by ID.

**Example URL**: GET https://item-manager-686w.onrender.com/api/items/1

**Success Response** (200 OK):
```json
{
  "id": 1,
  "name": "Wireless Earbuds",
  "description": "Noise-cancelling, 20-hour battery life",
  "price": 2499.99
}
```

**Error Response** (404 Not Found):  
If the ID does not exist.  
(Empty response body, status 404)

## Testing

Recommended tools: **Postman**, **curl**, or Insomnia.

**Example – Add an item** (curl):
```bash
curl -X POST https://item-manager-686w.onrender.com/api/items \
  -H "Content-Type: application/json" \
  -d '{"name":"Smartphone","description":"Latest model with 5G","price":29999.99}'
```

**Example – Get an item** (curl):
```bash
curl https://item-manager-686w.onrender.com/api/items/1
```

## Implementation Details
- **Storage**: In-memory ArrayList (non-persistent — data is lost when the application restarts)
- **ID Generation**: Auto-incrementing Long starting from 1
- **Validation**: Simple check that `name` and `description` are present and not null/empty/blank
- **No database**, no authentication, no pagination (kept minimal as per sample task)

## Hosted Demo
Live URL: https://item-manager-686w.onrender.com

GitHub Repository: https://github.com/jagritirsharma/item-manager

Questions or feedback? Feel free to contact.

Submitted by: Jagriti Sharma
```

