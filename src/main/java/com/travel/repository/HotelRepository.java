package com.travel.repository;

import com.travel.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    
    // Search by name or city (case-insensitive)
    @Query("SELECT h FROM Hotel h WHERE " +
           "LOWER(h.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(h.city) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Hotel> searchByNameOrCity(@Param("query") String query);
    
    // Find by city
    List<Hotel> findByCityIgnoreCase(String city);
    
    // Filter by price range
    List<Hotel> findByPricePerNightBetween(Double minPrice, Double maxPrice);
    
    // Filter by rating
    List<Hotel> findByRatingGreaterThanEqual(Double minRating);
    
    // Complex filtering
    @Query("SELECT h FROM Hotel h WHERE " +
           "(:city IS NULL OR LOWER(h.city) = LOWER(:city)) AND " +
           "(:minPrice IS NULL OR h.pricePerNight >= :minPrice) AND " +
           "(:maxPrice IS NULL OR h.pricePerNight <= :maxPrice) AND " +
           "(:minRating IS NULL OR h.rating >= :minRating)")
    List<Hotel> findWithFilters(
        @Param("city") String city,
        @Param("minPrice") Double minPrice,
        @Param("maxPrice") Double maxPrice,
        @Param("minRating") Double minRating
    );
    
    // Find budget hotels (lowest price)
    List<Hotel> findTop10ByOrderByPricePerNightAsc();
    
    // Find luxury hotels (highest rating)
    List<Hotel> findTop10ByOrderByRatingDesc();
}