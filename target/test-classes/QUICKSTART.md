# Quick Start Guide

## 🚀 Run the Application in 3 Steps

### Step 1: Build
```bash
cd travel-search-app
mvn clean install
```

### Step 2: Run
```bash
mvn spring-boot:run
```

### Step 3: Test
Open your browser or use curl:
```bash
curl http://localhost:8080/api/health
```

You should see: `Travel Search API is running!`

## 📝 Try These Examples

### Example 1: Search for Paris Hotels
```bash
curl "http://localhost:8080/api/search?query=Paris"
```

### Example 2: Find Budget Hotels
```bash
curl "http://localhost:8080/api/filter?maxPrice=100&minRating=4.0"
```

### Example 3: Get Budget Recommendations
```bash
curl "http://localhost:8080/api/recommend?preference=budget"
```

### Example 4: Find Hotels with Specific Amenities
```bash
curl "http://localhost:8080/api/recommend?preference=amenities&amenities=Pool,Spa,WiFi"
```

## 🔍 Explore the H2 Database

1. Open browser: `http://localhost:8080/h2-console`
2. Enter connection details:
   - JDBC URL: `jdbc:h2:mem:traveldb`
   - Username: `sa`
   - Password: (leave empty)
3. Click "Connect"
4. Run SQL queries:
```sql
SELECT * FROM hotels;
SELECT * FROM hotel_amenities;
```

## 📊 Import Postman Collection

1. Open Postman
2. Click "Import"
3. Select `postman_collection.json`
4. Start testing all endpoints!


## 🛠️ Troubleshooting

### Port 8080 Already in Use?
Change the port in `src/main/resources/application.yml`:
```yaml
server:
  port: 8081
```

### Application Won't Start?
Check Java version:
```bash
java -version
```
Should be 17 or higher.

### Need Help?
Check the full [README.md](README.md) for detailed documentation.
