package com.ghofrane.type.restControllers;


import com.ghofrane.type.config.Configuration;
import com.ghofrane.type.dto.TypeDto;
import com.ghofrane.type.service.TypeService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/types")
public class TypeController {
    private TypeService typeService;

//    @Value("${build.version}")
//    private String buildVersion;
//
//    @Autowired
//    Configuration configuration;


    public TypeController (TypeService typeService) {
        this.typeService = typeService;
    }

//    @GetMapping("/version")
//    public ResponseEntity<String> version()
//    {
//        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
//    }

    @GetMapping("{nom}")
    public ResponseEntity<TypeDto> getTypeByNom(@PathVariable("nom") String nom) {
        return new ResponseEntity<>(typeService.getTypeByNom(nom), HttpStatus.OK);
    }
//    @GetMapping("/author")
//    public ResponseEntity<String> retrieveAuthorInfo() {
//        return ResponseEntity.status(HttpStatus.OK)
//                .body(configuration.getName()+" "+configuration.getEmail() );
//    }
}
