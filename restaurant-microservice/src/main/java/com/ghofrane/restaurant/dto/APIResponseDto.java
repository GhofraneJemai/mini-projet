package com.ghofrane.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class APIResponseDto {
    private RestaurantDto restaurantDto;
    private TypeDto typeDto;
}
