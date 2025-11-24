package com.ghofrane.restaurant.service;

import com.ghofrane.restaurant.dto.RestaurantDto;
import com.ghofrane.restaurant.dto.APIResponseDto;
import com.ghofrane.restaurant.entities.Restaurant;

import java.util.List;

public interface RestaurantService {

    APIResponseDto getRestaurantByNom(String nom);
    APIResponseDto getRestaurantById(Long id);  // use Long to match implementation

}
