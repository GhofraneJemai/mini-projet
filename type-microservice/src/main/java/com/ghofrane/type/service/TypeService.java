package com.ghofrane.type.service;


import com.ghofrane.type.dto.TypeDto;

public interface TypeService {
    TypeDto getTypeByNom(String nomType);
}
