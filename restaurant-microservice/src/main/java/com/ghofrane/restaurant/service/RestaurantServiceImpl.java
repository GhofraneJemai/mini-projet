package com.ghofrane.restaurant.service;

import com.ghofrane.restaurant.dto.APIResponseDto;
import com.ghofrane.restaurant.dto.RestaurantDto;
import com.ghofrane.restaurant.dto.TypeDto;
import com.ghofrane.restaurant.entities.Restaurant;
import com.ghofrane.restaurant.repos.RestaurantRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class RestaurantServiceImpl implements RestaurantService {

    private RestaurantRepository repo;
    //    private WebClient webClient; // inject WebClient for calling other services
    private APIClient apiClient;
    //avec webclient:
//    @Override
//    public APIResponseDto getRestaurantByNom(String nom) {
//        Restaurant rest = repo.findByNomRestaurant(nom);
//
//        // fetch Type info from another service
//        TypeDto typeDto = webClient.get()
//                .uri("http://localhost:8099/api/types/" + rest.getNomType())
//                .retrieve()
//                .bodyToMono(TypeDto.class)
//                .block();
//
//        RestaurantDto restaurantDto = new RestaurantDto(
//                rest.getIdRestaurant(),
//                rest.getNomRestaurant(),
//                rest.getAdresseRestaurant(),
//                rest.getDateOuverture(),
//                rest.getEmail(),
//                rest.getNomType()
//        );
//
//        APIResponseDto response = new APIResponseDto();
//        response.setRestaurantDto(restaurantDto);
//        response.setTypeDto(typeDto);
//
//        return response;
//    }
//
//    @Override
//    public APIResponseDto getRestaurantById(Long id) {
//        Restaurant rest = repo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));
//
//        TypeDto typeDto = webClient.get()
//                .uri("http://localhost:8099/api/types/" + rest.getNomType())
//                .retrieve()
//                .bodyToMono(TypeDto.class)
//                .block();
//
//        RestaurantDto restaurantDto = new RestaurantDto(
//                rest.getIdRestaurant(),
//                rest.getNomRestaurant(),
//                rest.getAdresseRestaurant(),
//                rest.getDateOuverture(),
//                rest.getEmail(),
//                rest.getNomType()
//        );
//
//        APIResponseDto response = new APIResponseDto();
//        response.setRestaurantDto(restaurantDto);
//        response.setTypeDto(typeDto);
//
//        return response;
//    }
    //avec apiclient:
    @Override
    public APIResponseDto getRestaurantByNom(String nom) {
        Restaurant restaurant = repo.findByNomRestaurant(nom);
        if (restaurant == null) {
            throw new RuntimeException("Restaurant not found with name: " + nom);
        }

        TypeDto typeDto = apiClient.getTypeByNom(restaurant.getNomType());
        Long typeId = (typeDto != null) ? typeDto.getIdType() : null;

        String dname = (typeDto != null) ? typeDto.getNomType() : "NOT AVAILABLE";

        RestaurantDto restaurantDto = new RestaurantDto(
                restaurant.getIdRestaurant(),
                restaurant.getNomRestaurant(),
                restaurant.getAdresseRestaurant(),
                restaurant.getDateOuverture(),
                restaurant.getEmail(),
                dname,
                typeId   // ✔ sécurisé
        );

        APIResponseDto response = new APIResponseDto();
        response.setRestaurantDto(restaurantDto);
        response.setTypeDto(typeDto);

        return response;
    }

    @Override
    public APIResponseDto getRestaurantById(Long id) {
        Restaurant restaurant = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));

        TypeDto typeDto = apiClient.getTypeByNom(restaurant.getNomType());
        Long typeId = (typeDto != null) ? typeDto.getIdType() : null;

        RestaurantDto restaurantDto = new RestaurantDto(
                restaurant.getIdRestaurant(),
                restaurant.getNomRestaurant(),
                restaurant.getAdresseRestaurant(),
                restaurant.getDateOuverture(),
                restaurant.getEmail(),
                restaurant.getNomType(),
                typeId   // ✔ sécurisé
        );

        APIResponseDto response = new APIResponseDto();
        response.setRestaurantDto(restaurantDto);
        response.setTypeDto(typeDto);

        return response;
    }

}
