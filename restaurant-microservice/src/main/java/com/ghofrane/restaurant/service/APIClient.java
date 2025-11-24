package com.ghofrane.restaurant.service;

import com.ghofrane.restaurant.dto.TypeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "http://localhost:8099", value = "TYPE-SERVICE")
@FeignClient(name = "TYPE")
//@FeignClient(name = "TYPE",fallback = TypeFallback.class)

public interface APIClient {

    @GetMapping("/api/types/{nomType}")
    TypeDto getTypeByNom(@PathVariable("nomType") String nomType);
}
