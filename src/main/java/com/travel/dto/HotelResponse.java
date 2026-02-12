package com.travel.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HotelResponse {
    
    private Long id;
    private String name;
    private String city;
    private Double pricePerNight;
    private Double rating;
    private List<String> amenities;
    private String description;
    private String imageUrl;
    private String recommendationReason; // For AI-enhanced recommendations
}
