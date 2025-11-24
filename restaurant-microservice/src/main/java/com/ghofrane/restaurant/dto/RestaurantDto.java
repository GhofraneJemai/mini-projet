package com.ghofrane.restaurant.dto;

import lombok.*;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantDto {
    private Long idRestaurant;
    private String nomRestaurant;
    private String adresseRestaurant;
    private Date dateOuverture;
    private String email;
    private String nomType;
    private Long idType;

}
