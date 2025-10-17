package com.app.aircraft_application.controller;

import com.app.aircraft_application.domain.CityName;
import com.app.aircraft_application.domain.dto.CityNameDto;
import com.app.aircraft_application.mapper.CityNameMapper;
import com.app.aircraft_application.service.CityNameDbService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/v1/city_names")
public class CityNameController {
    @Autowired
    private CityNameDbService cityNameDbService;

    @GetMapping
    public List<CityNameDto> getAll() {
        return cityNameDbService.getCityNames();
    }

    @GetMapping("/find/by/city/{cityName}")
    public CityNameDto findByCityName(@PathVariable("cityName") String cityName) {
        return CityNameMapper.mapToCityNameDto(cityNameDbService.findCityNameByCityName(cityName));
    }

    @PostMapping(value = "/add", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CityNameDto> addCityName(@Valid @RequestBody CityNameDto cityNameDto) {
        CityName cityName = CityNameMapper.mapToCityName(new CityNameDto(
                null,
                cityNameDto.getCityName(),
                cityNameDto.getPostcode()
        ));
        return ResponseEntity.ok(CityNameMapper.mapToCityNameDto(cityNameDbService.save(cityName)));
    }
}
