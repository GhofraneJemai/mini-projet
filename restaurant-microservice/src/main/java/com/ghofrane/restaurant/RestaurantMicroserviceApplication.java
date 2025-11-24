package com.ghofrane.restaurant;

import com.ghofrane.restaurant.entities.Restaurant;
import com.ghofrane.restaurant.repos.RestaurantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Date;

@EnableFeignClients
@SpringBootApplication
public class RestaurantMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestaurantMicroserviceApplication.class, args);
    }
    @Bean
    CommandLineRunner start(RestaurantRepository repo) {
        return args -> {
            repo.save(Restaurant.builder()
                    .nomRestaurant("La Table du Chef")
                    .adresseRestaurant("Tunis, Centre-Ville")
                    .dateOuverture(new Date())
                    .email("contact@latable.tn")
                    .nomType("Cuisine Française")
                    .build());

            repo.save(Restaurant.builder()
                    .nomRestaurant("Pizza Express")
                    .adresseRestaurant("Sousse")
                    .dateOuverture(new Date())
                    .email("pizza@express.tn")
                    .nomType("Fast Food")
                    .build());
        };
    }
    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }


}
