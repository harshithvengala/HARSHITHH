package com.viswakarma.dto;

import lombok.Data;

@Data
public class LayoutSuggestionDto {
    private Integer floorNumber;
    private Integer totalRooms;
    private LayoutConfigDto layoutConfig;
    private String suggestions;

    @Data
    public static class LayoutConfigDto {
        private Integer bedrooms;
        private Integer bathrooms;
        private Integer kitchen;
        private Integer livingRoom;
        private Integer diningRoom;
        private Integer balconies;
        private Integer utilities;
    }
}
