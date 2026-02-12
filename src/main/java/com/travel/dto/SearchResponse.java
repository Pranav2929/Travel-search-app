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


public class SearchResponse {
    // Add these three new fields
    private Integer currentPage;
    private Integer pageSize;
    private Integer totalPages;
    private List<HotelResponse> hotels;
    private int totalResults;
    private String searchQuery;
    private String sortBy;
}
