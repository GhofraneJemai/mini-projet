package com.ghofrane.type.service;


import com.ghofrane.type.dto.TypeDto;
import com.ghofrane.type.entities.Type;
import com.ghofrane.type.repos.TypeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class TypeServiceImpl implements TypeService {

    private TypeRepository typeRepository;

    @Override
    public TypeDto getTypeByNom(String nomType) {
        Type type = typeRepository.findByNomType(nomType);
        return new TypeDto(type.getId(), type.getNomType());
    }
}
