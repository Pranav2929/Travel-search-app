package com.travel.service;

import com.travel.dto.HotelResponse;
import com.travel.dto.SearchResponse;
import com.travel.model.Hotel;
import com.travel.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TravelService {
    
    private final HotelRepository hotelRepository;
    
    /**
     * Search hotels by query string (name or city) with pagination
     */
    public SearchResponse search(String query, String sortBy, Integer page, Integer size) {
        log.info("Searching hotels with query: {}, sortBy: {}, page: {}, size: {}", 
                 query, sortBy, page, size);
        
        List<Hotel> hotels;
        if (query == null || query.isBlank()) {
            hotels = hotelRepository.findAll();
        } else {
            hotels = hotelRepository.searchByNameOrCity(query);
        }
        
        // Apply sorting
        hotels = applySorting(hotels, sortBy);
        
        // Get total count before pagination
        int totalResults = hotels.size();
        
        // Apply pagination
        List<Hotel> paginatedHotels = applyPagination(hotels, page, size);
        
        List<HotelResponse> hotelResponses = paginatedHotels.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        
        return SearchResponse.builder()
                .hotels(hotelResponses)
                .totalResults(totalResults)
                .currentPage(page)
                .pageSize(size)
                .totalPages(calculateTotalPages(totalResults, size))
                .searchQuery(query)
                .sortBy(sortBy)
                .build();
    }
    
    /**
     * Filter hotels by multiple criteria with pagination
     */
    public SearchResponse filter(String city, Double minPrice, Double maxPrice, 
                                 Double minRating, String sortBy, Integer page, Integer size) {
        log.info("Filtering hotels - city: {}, price: {}-{}, minRating: {}, sortBy: {}, page: {}, size: {}", 
                 city, minPrice, maxPrice, minRating, sortBy, page, size);
        
        List<Hotel> hotels = hotelRepository.findWithFilters(city, minPrice, maxPrice, minRating);
        
        // Apply sorting
        hotels = applySorting(hotels, sortBy);
        
        // Get total count before pagination
        int totalResults = hotels.size();
        
        // Apply pagination
        List<Hotel> paginatedHotels = applyPagination(hotels, page, size);
        
        List<HotelResponse> hotelResponses = paginatedHotels.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        
        return SearchResponse.builder()
                .hotels(hotelResponses)
                .totalResults(totalResults)
                .currentPage(page)
                .pageSize(size)
                .totalPages(calculateTotalPages(totalResults, size))
                .searchQuery(buildFilterQuery(city, minPrice, maxPrice, minRating))
                .sortBy(sortBy)
                .build();
    }
    
    /**
     * Get recommendations based on preference
     */
    public List<HotelResponse> recommend(String preference, String city, List<String> amenities) {
        log.info("Getting recommendations for preference: {}, city: {}, amenities: {}", 
                 preference, city, amenities);
        
        List<Hotel> hotels;
        
        switch (preference.toLowerCase()) {
            case "budget":
                hotels = recommendBudget(city);
                hotels.forEach(h -> log.debug("Budget recommendation: {} - ${}", 
                                              h.getName(), h.getPricePerNight()));
                return hotels.stream()
                        .map(h -> mapToResponse(h, "Best value - Low price with good rating"))
                        .collect(Collectors.toList());
                
            case "luxury":
                hotels = recommendLuxury(city);
                hotels.forEach(h -> log.debug("Luxury recommendation: {} - Rating: {}", 
                                              h.getName(), h.getRating()));
                return hotels.stream()
                        .map(h -> mapToResponse(h, "Premium choice - Highest rated"))
                        .collect(Collectors.toList());
                
            case "amenities":
                hotels = recommendByAmenities(city, amenities);
                return hotels.stream()
                        .map(h -> mapToResponse(h, 
                            "Matches " + countMatchingAmenities(h, amenities) + 
                            " of your preferred amenities"))
                        .collect(Collectors.toList());
                
            default:
                log.warn("Unknown preference: {}, returning budget recommendations", preference);
                hotels = recommendBudget(city);
                return hotels.stream()
                        .map(this::mapToResponse)
                        .collect(Collectors.toList());
        }
    }
    
    /**
     * Recommend budget-friendly hotels (best value for money)
     */
    private List<Hotel> recommendBudget(String city) {
        List<Hotel> allHotels = city != null && !city.isBlank() 
                ? hotelRepository.findByCityIgnoreCase(city)
                : hotelRepository.findAll();
        
        // Sort by price, then by rating (descending) to get best value
        return allHotels.stream()
                .sorted(Comparator.comparing(Hotel::getPricePerNight)
                        .thenComparing(Comparator.comparing(Hotel::getRating).reversed()))
                .limit(10)
                .collect(Collectors.toList());
    }
    
    /**
     * Recommend luxury hotels (highest rated)
     */
    private List<Hotel> recommendLuxury(String city) {
        List<Hotel> allHotels = city != null && !city.isBlank() 
                ? hotelRepository.findByCityIgnoreCase(city)
                : hotelRepository.findAll();
        
        // Sort by rating (descending), then by price (descending)
        return allHotels.stream()
                .sorted(Comparator.comparing(Hotel::getRating).reversed()
                        .thenComparing(Comparator.comparing(Hotel::getPricePerNight).reversed()))
                .limit(10)
                .collect(Collectors.toList());
    }
    
    /**
     * Recommend hotels based on amenities match
     */
    private List<Hotel> recommendByAmenities(String city, List<String> requestedAmenities) {
        if (requestedAmenities == null || requestedAmenities.isEmpty()) {
            log.warn("No amenities provided, returning all hotels");
            return city != null && !city.isBlank() 
                    ? hotelRepository.findByCityIgnoreCase(city)
                    : hotelRepository.findAll();
        }
        
        List<Hotel> allHotels = city != null && !city.isBlank() 
                ? hotelRepository.findByCityIgnoreCase(city)
                : hotelRepository.findAll();
        
        // Sort by number of matching amenities (descending)
        return allHotels.stream()
                .sorted(Comparator.comparing((Hotel h) -> countMatchingAmenities(h, requestedAmenities))
                        .reversed()
                        .thenComparing(Comparator.comparing(Hotel::getRating).reversed()))
                .limit(10)
                .collect(Collectors.toList());
    }
    
    /**
     * Count how many requested amenities a hotel has
     */
    private int countMatchingAmenities(Hotel hotel, List<String> requestedAmenities) {
        if (requestedAmenities == null || hotel.getAmenities() == null) {
            return 0;
        }
        
        List<String> hotelAmenitiesLower = hotel.getAmenities().stream()
                .map(String::toLowerCase)
                .collect(Collectors.toList());
        
        return (int) requestedAmenities.stream()
                .map(String::toLowerCase)
                .filter(hotelAmenitiesLower::contains)
                .count();
    }
    
    /**
     * Apply sorting to hotel list
     */
    private List<Hotel> applySorting(List<Hotel> hotels, String sortBy) {
        if (sortBy == null || sortBy.isBlank()) {
            return hotels;
        }
        
        return switch (sortBy.toLowerCase()) {
            case "price_asc" -> hotels.stream()
                    .sorted(Comparator.comparing(Hotel::getPricePerNight))
                    .collect(Collectors.toList());
            case "price_desc" -> hotels.stream()
                    .sorted(Comparator.comparing(Hotel::getPricePerNight).reversed())
                    .collect(Collectors.toList());
            case "rating_asc" -> hotels.stream()
                    .sorted(Comparator.comparing(Hotel::getRating))
                    .collect(Collectors.toList());
            case "rating_desc" -> hotels.stream()
                    .sorted(Comparator.comparing(Hotel::getRating).reversed())
                    .collect(Collectors.toList());
            case "name" -> hotels.stream()
                    .sorted(Comparator.comparing(Hotel::getName))
                    .collect(Collectors.toList());
            default -> {
                log.warn("Unknown sort option: {}, returning unsorted", sortBy);
                yield hotels;
            }
        };
    }
    
    /**
     * Build filter query string for response
     */
    private String buildFilterQuery(String city, Double minPrice, Double maxPrice, Double minRating) {
        StringBuilder query = new StringBuilder();
        if (city != null) query.append("city=").append(city).append(" ");
        if (minPrice != null) query.append("minPrice=").append(minPrice).append(" ");
        if (maxPrice != null) query.append("maxPrice=").append(maxPrice).append(" ");
        if (minRating != null) query.append("minRating=").append(minRating);
        return query.toString().trim();
    }
    
    /**
     * Map Hotel entity to HotelResponse DTO
     */
    private HotelResponse mapToResponse(Hotel hotel) {
        return mapToResponse(hotel, null);
    }
    
    /**
     * Map Hotel entity to HotelResponse DTO with recommendation reason
     */
    private HotelResponse mapToResponse(Hotel hotel, String recommendationReason) {
        return HotelResponse.builder()
                .id(hotel.getId())
                .name(hotel.getName())
                .city(hotel.getCity())
                .pricePerNight(hotel.getPricePerNight())
                .rating(hotel.getRating())
                .amenities(hotel.getAmenities())
                .description(hotel.getDescription())
                .imageUrl(hotel.getImageUrl())
                .recommendationReason(recommendationReason)
                .build();
    }
    
    /**
     * Apply pagination to a list of hotels
     */
    private List<Hotel> applyPagination(List<Hotel> hotels, Integer page, Integer size) {
        // Default values if not provided
        int currentPage = page != null ? page : 0;
        int pageSize = size != null ? size : 10;
        
        // Calculate start and end indices
        int startIndex = currentPage * pageSize;
        int endIndex = Math.min(startIndex + pageSize, hotels.size());
        
        // Return empty list if start index is beyond list size
        if (startIndex >= hotels.size()) {
            return List.of();
        }
        
        return hotels.subList(startIndex, endIndex);
    }
    
    /**
     * Calculate total number of pages
     */
    private int calculateTotalPages(int totalResults, Integer size) {
        int pageSize = size != null ? size : 10;
        return (int) Math.ceil((double) totalResults / pageSize);
    }
}