package com.ghofrane.restaurant.service;

import com.ghofrane.restaurant.dto.TypeDto;
import org.springframework.stereotype.Component;

@Component
public class TypeFallback implements APIClient {

    @Override
    public TypeDto getTypeByNom(String nomType) {
        return null;
    }
}
