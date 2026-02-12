# API Documentation Summary

## Base URL
```
http://localhost:8080/api
```

## Endpoints Overview

| Method | Endpoint | Purpose | Required Params |
|--------|----------|---------|-----------------|
| GET | `/search` | Search hotels | None (query optional) |
| GET | `/filter` | Filter hotels | None (all filters optional) |
| GET | `/recommend` | Get recommendations | preference |
| GET | `/health` | Health check | None |

## 1. Search Endpoint

**URL:** `/api/search`

**Query Parameters:**
- `query` (string, optional): Search by hotel name or city
- `sortBy` (string, optional): Sort results
  - `price_asc`, `price_desc`, `rating_asc`, `rating_desc`, `name`

**Example Requests:**
```bash
# Get all hotels
curl "http://localhost:8080/api/search"

# Search Paris, sort by price
curl "http://localhost:8080/api/search?query=Paris&sortBy=price_asc"

# Search by hotel name
curl "http://localhost:8080/api/search?query=Luxury"
```

**Response Format:**
```json
{
  "hotels": [
    {
      "id": 1,
      "name": "Hotel Name",
      "city": "City",
      "pricePerNight": 100.0,
      "rating": 4.5,
      "amenities": ["WiFi", "Pool"],
      "description": "Description",
      "imageUrl": "url"
    }
  ],
  "totalResults": 10,
  "searchQuery": "Paris",
  "sortBy": "price_asc"
}
```

## 2. Filter Endpoint

**URL:** `/api/filter`

**Query Parameters:**
- `city` (string, optional): Filter by city
- `minPrice` (number, optional): Minimum price per night
- `maxPrice` (number, optional): Maximum price per night
- `minRating` (number, optional): Minimum rating (0-5)
- `sortBy` (string, optional): Same as search

**Validation Rules:**
- `minPrice` >= 0
- `maxPrice` >= 0
- `minPrice` <= `maxPrice`
- `minRating` between 0 and 5

**Example Requests:**
```bash
# Budget hotels in Paris
curl "http://localhost:8080/api/filter?city=Paris&maxPrice=100"

# High-rated hotels
curl "http://localhost:8080/api/filter?minRating=4.5&sortBy=price_asc"

# Price range with rating filter
curl "http://localhost:8080/api/filter?minPrice=100&maxPrice=300&minRating=4.0"
```

## 3. Recommend Endpoint

**URL:** `/api/recommend`

**Query Parameters:**
- `preference` (string, required): Recommendation type
  - `budget` - Best value hotels
  - `luxury` - Highest rated hotels
  - `amenities` - Match desired amenities
- `city` (string, optional): Filter by city
- `amenities` (array, optional): Desired amenities (comma-separated)

**Example Requests:**
```bash
# Budget recommendations
curl "http://localhost:8080/api/recommend?preference=budget"

# Luxury hotels in Paris
curl "http://localhost:8080/api/recommend?preference=luxury&city=Paris"

# Hotels with pool and spa
curl "http://localhost:8080/api/recommend?preference=amenities&amenities=Pool,Spa"

# Complete example
curl "http://localhost:8080/api/recommend?preference=amenities&city=Tokyo&amenities=WiFi,Restaurant,Gym"
```

**Response Format:**
```json
[
  {
    "id": 1,
    "name": "Hotel Name",
    "city": "City",
    "pricePerNight": 100.0,
    "rating": 4.5,
    "amenities": ["WiFi", "Pool"],
    "description": "Description",
    "imageUrl": "url",
    "recommendationReason": "Best value - Low price with good rating"
  }
]
```

**Recommendation Reasons:**
- Budget: `"Best value - Low price with good rating"`
- Luxury: `"Premium choice - Highest rated"`
- Amenities: `"Matches {count} of your preferred amenities"`

## Available Amenities

Common amenities in the dataset:
- WiFi
- Pool
- Spa
- Restaurant
- Bar
- Gym
- Room Service
- Breakfast
- Concierge
- Butler
- Beach Access
- Business Center
- Traditional Bath
- Garden
- Rooftop Terrace
- Art Gallery
- Helicopter Pad
- Private Beach

## Error Responses

**400 Bad Request**
- Invalid parameters (e.g., negative price, invalid rating range)
```json
HTTP 400
```

**500 Internal Server Error**
- Server error during processing
```json
HTTP 500
```

## Sort Options Reference

| Sort Option | Description |
|-------------|-------------|
| `price_asc` | Price: Low to High |
| `price_desc` | Price: High to Low |
| `rating_asc` | Rating: Low to High |
| `rating_desc` | Rating: High to Low ⭐ (default) |
| `name` | Name: A to Z |

## Cities Available

- Paris, France
- London, UK
- Tokyo, Japan
- New York, USA
- Barcelona, Spain
- Sydney, Australia
- Dubai, UAE

## Rate Limits

No rate limiting implemented in this version.

## CORS

Cross-Origin Resource Sharing is enabled for all origins (`*`).

## Response Times

Expected response times:
- Search: < 100ms
- Filter: < 100ms
- Recommend: < 150ms

## Testing Tips

### Using curl
```bash
# Pretty print JSON response
curl -s "http://localhost:8080/api/search?query=Paris" | json_pp

# Save response to file
curl "http://localhost:8080/api/search" > response.json
```

### Using Postman
1. Import `postman_collection.json`
2. All endpoints pre-configured
3. Environment variables not required

### Using Browser
Simply paste URLs in browser for GET requests:
```
http://localhost:8080/api/search?query=Paris
```
