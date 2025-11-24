package com.ghofrane.restaurant.restControllers;

import com.ghofrane.restaurant.dto.APIResponseDto;
import com.ghofrane.restaurant.dto.RestaurantDto;
import com.ghofrane.restaurant.service.RestaurantService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.ghofrane.restaurant.config.Configuration;

import java.util.List;


@RestController
@RequestMapping("/api/restaurants")
@AllArgsConstructor
public class RestaurantController {
    @Autowired
    Configuration configuration;
    private final RestaurantService service;

    @GetMapping("/{nom}")
    public ResponseEntity<APIResponseDto> getRestaurantByNom(@PathVariable String nom) {
        APIResponseDto response = service.getRestaurantByNom(nom);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/id/{id}")
    public ResponseEntity<APIResponseDto> getRestaurantById(@PathVariable Long id) {
        APIResponseDto response = service.getRestaurantById(id);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/author")
    public ResponseEntity<String> retrieveAuthorInfo() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(configuration.getName()+" "+configuration.getEmail() );
    }
}
