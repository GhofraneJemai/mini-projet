package com.ghofrane.restaurant.repos;

import com.ghofrane.restaurant.entities.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    Restaurant findByNomRestaurant(String nomRestaurant);
    List<Restaurant> findByNomType(String nomType);

}
