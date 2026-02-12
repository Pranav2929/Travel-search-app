# Travel Search & Recommendation API

A professional Java Spring Boot REST API for travel search and hotel recommendations with clean architecture, business logic.

## 🏗️ Architecture

This project follows a **layered architecture** pattern:

```
┌─────────────────────────────────────┐
│     Controller Layer                │  ← REST Endpoints
│     (TravelController)              │
└────────────┬────────────────────────┘
             │
┌────────────▼────────────────────────┐
│     Service Layer                   │  ← Business Logic
│     (TravelService)                 │
└────────────┬────────────────────────┘
             │
┌────────────▼────────────────────────┐
│     Repository Layer                │  ← Data Access
│     (HotelRepository)               │
└────────────┬────────────────────────┘
             │
┌────────────▼────────────────────────┐
│     Database (H2)                   │  ← Persistence
│     (Hotel Entity)                  │
└─────────────────────────────────────┘
```

### Key Components

- **Controller**: Handles HTTP requests, input validation, and response formatting
- **Service**: Implements core business logic for search, filtering, and recommendations
- **Repository**: JPA-based data access with custom queries
- **Model**: Domain entities (Hotel)
- **DTO**: Data Transfer Objects for API responses

## 🚀 Features

### 1. Search Hotels
- Search by hotel name or city (case-insensitive)
- Sort results by price or rating
- Returns comprehensive hotel information

### 2. Advanced Filtering
- Filter by city, price range, and minimum rating
- Combine multiple filters
- Sort filtered results

### 3. Smart Recommendations
Three recommendation strategies:

#### Budget Mode
- Finds hotels with the lowest prices
- Prioritizes best value (low price + good rating)
- Perfect for cost-conscious travelers

#### Luxury Mode
- Recommends highest-rated hotels
- Prioritizes premium experiences
- Considers both rating and price tier

#### Amenities Mode
- Matches hotels based on desired amenities
- Ranks by number of matching features
- Customizable amenity preferences

## 📋 API Endpoints

### Base URL
```
http://localhost:8080/api
```

### 1. Search Hotels
```http
GET /api/search?query={searchTerm}&sortBy={sortOption}
```

**Parameters:**
- `query` (optional): Search term (hotel name or city)
- `sortBy` (optional): Sorting option
  - `price_asc` - Price low to high
  - `price_desc` - Price high to low
  - `rating_asc` - Rating low to high
  - `rating_desc` - Rating high to low (default)
  - `name` - Alphabetical by name

**Example:**
```bash
curl "http://localhost:8080/api/search?query=Paris&sortBy=price_asc"
```

**Response:**
```json
{
  "hotels": [
    {
      "id": 1,
      "name": "Budget Inn Paris",
      "city": "Paris",
      "pricePerNight": 75.0,
      "rating": 4.2,
      "amenities": ["WiFi", "Breakfast"],
      "description": "Affordable accommodation near major attractions",
      "imageUrl": "https://example.com/budget-paris.jpg"
    }
  ],
  "totalResults": 3,
  "searchQuery": "Paris",
  "sortBy": "price_asc"
}
```

### 2. Filter Hotels
```http
GET /api/filter?city={city}&minPrice={min}&maxPrice={max}&minRating={rating}&sortBy={sort}
```

**Parameters:**
- `city` (optional): Filter by city name
- `minPrice` (optional): Minimum price per night
- `maxPrice` (optional): Maximum price per night
- `minRating` (optional): Minimum rating (0-5)
- `sortBy` (optional): Same as search endpoint

**Example:**
```bash
curl "http://localhost:8080/api/filter?city=Paris&minPrice=50&maxPrice=200&minRating=4.0&sortBy=rating_desc"
```

**Response:**
```json
{
  "hotels": [...],
  "totalResults": 2,
  "searchQuery": "city=Paris minPrice=50.0 maxPrice=200.0 minRating=4.0",
  "sortBy": "rating_desc"
}
```

### 3. Get Recommendations
```http
GET /api/recommend?preference={type}&city={city}&amenities={list}
```

**Parameters:**
- `preference` (required): Recommendation type
  - `budget` - Best value hotels
  - `luxury` - Highest rated hotels
  - `amenities` - Hotels matching desired amenities
- `city` (optional): Filter recommendations by city
- `amenities` (optional): Comma-separated list of desired amenities

**Examples:**

**Budget Recommendations:**
```bash
curl "http://localhost:8080/api/recommend?preference=budget&city=Paris"
```

**Luxury Recommendations:**
```bash
curl "http://localhost:8080/api/recommend?preference=luxury"
```

**Amenity-Based Recommendations:**
```bash
curl "http://localhost:8080/api/recommend?preference=amenities&amenities=WiFi,Pool,Spa"
```

**Response:**
```json
[
  {
    "id": 1,
    "name": "Budget Inn Paris",
    "city": "Paris",
    "pricePerNight": 75.0,
    "rating": 4.2,
    "amenities": ["WiFi", "Breakfast"],
    "description": "Affordable accommodation near major attractions",
    "recommendationReason": "Best value - Low price with good rating"
  }
]
```

### 4. Health Check
```http
GET /api/health
```

**Response:**
```
Travel Search API is running!
```

## 🧠 Recommendation Logic

### Budget Recommendation Algorithm
```java
1. Filter hotels by city (if specified)
2. Sort by:
   - Price (ascending) - lowest first
   - Rating (descending) - highest rated among similar prices
3. Return top 10 results
4. Reason: "Best value - Low price with good rating"
```

### Luxury Recommendation Algorithm
```java
1. Filter hotels by city (if specified)
2. Sort by:
   - Rating (descending) - highest rated first
   - Price (descending) - most expensive among similar ratings
3. Return top 10 results
4. Reason: "Premium choice - Highest rated"
```

### Amenities Recommendation Algorithm
```java
1. Filter hotels by city (if specified)
2. For each hotel:
   - Count matching amenities (case-insensitive)
3. Sort by:
   - Match count (descending) - most matches first
   - Rating (descending) - highest rated as tiebreaker
4. Return top 10 results
5. Reason: "Matches {count} of your preferred amenities"
```

## 🛠️ Technology Stack

- **Java 17** - Latest LTS version
- **Spring Boot 3.2.0** - Framework
- **Spring Data JPA** - Data access
- **H2 Database** - In-memory database
- **Lombok** - Boilerplate code reduction
- **Maven** - Build tool

## 📦 Project Structure

```
travel-search-app/
├── src/
│   ├── main/
│   │   ├── java/com/travel/
│   │   │   ├── TravelApplication.java       # Main application
│   │   │   ├── controller/
│   │   │   │   └── TravelController.java    # REST endpoints
│   │   │   ├── service/
│   │   │   │   └── TravelService.java       # Business logic
│   │   │   ├── repository/
│   │   │   │   └── HotelRepository.java     # Data access
│   │   │   ├── model/
│   │   │   │   └── Hotel.java               # Entity
│   │   │   └── dto/
│   │   │       ├── HotelResponse.java       # Response DTO
│   │   │       └── SearchResponse.java      # Search wrapper
│   │   └── resources/
│   │       ├── application.yml              # Configuration
│   │       └── data.sql                     # Seed data
│   └── test/
│       └── java/com/travel/
│           └── service/
│           
└── pom.xml                                  # Maven config
```

## 🏃 How to Run

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Steps

1. **Clone or Download the Project**
```bash
cd travel-search-app
```

2. **Build the Project**
```bash
mvn clean install
```

3. **Run the Application**
```bash
mvn spring-boot:run
```

4. **Access the API**
- API Base URL: `http://localhost:8080/api`
- H2 Console: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:traveldb`
  - Username: `sa`
  - Password: (leave empty)

### Run Tests
```bash
mvn test
```

## 📊 Sample Data

The application comes with 20 pre-loaded hotels across major cities:

| City | Hotels | Price Range | Rating Range |
|------|--------|-------------|--------------|
| Paris | 3 | $75 - $250 | 4.2 - 4.8 |
| London | 3 | $95 - $320 | 4.0 - 4.9 |
| Tokyo | 3 | $45 - $280 | 3.8 - 4.7 |
| New York | 3 | $120 - $350 | 4.1 - 4.9 |
| Barcelona | 3 | $110 - $200 | 4.3 - 4.7 |
| Sydney | 3 | $85 - $290 | 3.9 - 4.8 |
| Dubai | 2 | $180 - $450 | 4.5 - 5.0 |

## 🧪 Testing with Postman

### Import Collection

Create a Postman collection with these requests:

**1. Search All Hotels**
```
GET http://localhost:8080/api/search
```

**2. Search Paris Hotels**
```
GET http://localhost:8080/api/search?query=Paris&sortBy=price_asc
```

**3. Filter Budget Hotels**
```
GET http://localhost:8080/api/filter?minPrice=0&maxPrice=100&minRating=4.0
```

**4. Get Budget Recommendations**
```
GET http://localhost:8080/api/recommend?preference=budget
```

**5. Get Luxury Recommendations for Paris**
```
GET http://localhost:8080/api/recommend?preference=luxury&city=Paris
```

**6. Find Hotels with Pool and Spa**
```
GET http://localhost:8080/api/recommend?preference=amenities&amenities=Pool,Spa
```

## 🎯 Engineering Best Practices

### 1. Clean Architecture
- **Separation of Concerns**: Each layer has a single responsibility
- **Dependency Rule**: Dependencies point inward (Controller → Service → Repository)
- **Testability**: Business logic isolated in service layer

### 2. Input Validation
```java
// Price validation
if (minPrice != null && minPrice < 0) {
    return ResponseEntity.badRequest().build();
}

// Rating validation
if (minRating != null && (minRating < 0 || minRating > 5)) {
    return ResponseEntity.badRequest().build();
}
```

### 3. Error Handling
```java
try {
    SearchResponse response = travelService.search(query, sortBy);
    return ResponseEntity.ok(response);
} catch (Exception e) {
    log.error("Error during search", e);
    return ResponseEntity.internalServerError().build();
}
```

### 4. Logging
```java
log.info("Search request - query: {}, sortBy: {}", query, sortBy);
log.debug("Budget recommendation: {} - ${}", h.getName(), h.getPricePerNight());
log.warn("Invalid preference: {}", preference);
log.error("Error during search", e);
```

### 5. DTOs for API Responses
- Separates internal model from API contract
- Allows adding computed fields (e.g., `recommendationReason`)
- Prevents exposing internal implementation


### Other Improvements
- Pagination for large result sets
- Distance-based search (geolocation)
- Availability calendar integration
- User preferences and history
- Reviews and ratings system
- Image upload and management


