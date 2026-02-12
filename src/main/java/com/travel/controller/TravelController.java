package com.travel.controller;

import com.travel.dto.HotelResponse;
import com.travel.dto.SearchResponse;
import com.travel.service.TravelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class TravelController {
    
    private final TravelService travelService;
    
    /**
     * Search endpoint with pagination
     * GET /api/search?query=paris&sortBy=price_asc&page=0&size=10
     */
    @GetMapping("/search")
    public ResponseEntity<SearchResponse> search(
            @RequestParam(required = false) String query,
            @RequestParam(required = false, defaultValue = "rating_desc") String sortBy,
            @RequestParam(required = false, defaultValue = "0") Integer page,
            @RequestParam(required = false, defaultValue = "10") Integer size) {
        
        log.info("Search request - query: {}, sortBy: {}, page: {}, size: {}", 
                 query, sortBy, page, size);
        
        // Validate pagination parameters
        if (page < 0) {
            log.warn("Invalid page number: {}", page);
            return ResponseEntity.badRequest().build();
        }
        if (size < 1 || size > 100) {
            log.warn("Invalid page size: {}", size);
            return ResponseEntity.badRequest().build();
        }
        
        try {
            SearchResponse response = travelService.search(query, sortBy, page, size);
            log.info("Search completed - found {} results, page {}/{}", 
                     response.getTotalResults(), response.getCurrentPage() + 1, response.getTotalPages());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error during search", e);
            return ResponseEntity.internalServerError().build();
        }
    }
    
    /**
     * Filter endpoint with pagination
     * GET /api/filter?city=Paris&minPrice=50&maxPrice=200&minRating=4.0&sortBy=price_asc&page=0&size=10
     */
    @GetMapping("/filter")
    public ResponseEntity<SearchResponse> filter(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Double minRating,
            @RequestParam(required = false, defaultValue = "rating_desc") String sortBy,
            @RequestParam(required = false, defaultValue = "0") Integer page,
            @RequestParam(required = false, defaultValue = "10") Integer size) {
        
        log.info("Filter request - city: {}, price: {}-{}, minRating: {}, sortBy: {}, page: {}, size: {}", 
                 city, minPrice, maxPrice, minRating, sortBy, page, size);
        
        // Input validation
        if (minPrice != null && minPrice < 0) {
            log.warn("Invalid minPrice: {}", minPrice);
            return ResponseEntity.badRequest().build();
        }
        if (maxPrice != null && maxPrice < 0) {
            log.warn("Invalid maxPrice: {}", maxPrice);
            return ResponseEntity.badRequest().build();
        }
        if (minPrice != null && maxPrice != null && minPrice > maxPrice) {
            log.warn("minPrice {} greater than maxPrice {}", minPrice, maxPrice);
            return ResponseEntity.badRequest().build();
        }
        if (minRating != null && (minRating < 0 || minRating > 5)) {
            log.warn("Invalid minRating: {}", minRating);
            return ResponseEntity.badRequest().build();
        }
        if (page < 0) {
            log.warn("Invalid page number: {}", page);
            return ResponseEntity.badRequest().build();
        }
        if (size < 1 || size > 100) {
            log.warn("Invalid page size: {}", size);
            return ResponseEntity.badRequest().build();
        }
        
        try {
            SearchResponse response = travelService.filter(city, minPrice, maxPrice, minRating, sortBy, page, size);
            log.info("Filter completed - found {} results, page {}/{}", 
                     response.getTotalResults(), response.getCurrentPage() + 1, response.getTotalPages());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error during filtering", e);
            return ResponseEntity.internalServerError().build();
        }
    }
    
    /**
     * Recommend endpoint
     * GET /api/recommend?preference=budget&city=Paris&amenities=WiFi,Pool
     */
    @GetMapping("/recommend")
    public ResponseEntity<List<HotelResponse>> recommend(
            @RequestParam(defaultValue = "budget") String preference,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) List<String> amenities) {
        
        log.info("Recommendation request - preference: {}, city: {}, amenities: {}", 
                 preference, city, amenities);
        
        // Input validation
        if (!isValidPreference(preference)) {
            log.warn("Invalid preference: {}", preference);
            return ResponseEntity.badRequest().build();
        }
        
        try {
            List<HotelResponse> recommendations = travelService.recommend(preference, city, amenities);
            log.info("Recommendations completed - found {} hotels", recommendations.size());
            return ResponseEntity.ok(recommendations);
        } catch (Exception e) {
            log.error("Error during recommendation", e);
            return ResponseEntity.internalServerError().build();
        }
    }
    
    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Travel Search API is running!");
    }
    
    /**
     * Validate preference parameter
     */
    private boolean isValidPreference(String preference) {
        return preference != null && 
               (preference.equalsIgnoreCase("budget") || 
                preference.equalsIgnoreCase("luxury") || 
                preference.equalsIgnoreCase("amenities"));
    }
}