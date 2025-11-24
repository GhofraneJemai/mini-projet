package com.ghofrane.type;


import com.ghofrane.type.entities.Type;
import com.ghofrane.type.repos.TypeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TypeMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TypeMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(TypeRepository repo) {
        return args -> {
            repo.save(Type.builder().nomType("Cuisine Française").build());
            repo.save(Type.builder().nomType("Fast Food").build());
        };
    }
}
