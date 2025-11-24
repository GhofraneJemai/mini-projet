package com.ghofrane.type.repos;

import com.ghofrane.type.entities.Type;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin("http://localhost:4200/")
public interface TypeRepository extends JpaRepository<Type, Long> {
    Type findByNomType(String nomType);

}
