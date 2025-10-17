package com.app.aircraft_application.controller;

import com.app.aircraft_application.domain.CityName;
import com.app.aircraft_application.domain.Flight;
import com.app.aircraft_application.domain.dto.FlightDto;
import com.app.aircraft_application.mapper.FlightMapper;
import com.app.aircraft_application.service.CityNameDbService;
import com.app.aircraft_application.service.FlightDbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("/v1/flights")
public class FlightController {

    @Autowired
    private FlightDbService flightDbService;

    @Autowired
    private CityNameDbService cityNameDbService;

    @GetMapping
    public List<FlightDto> getFlights() {
        return FlightMapper.mapToFlightDtoList(flightDbService.findAll());
    }

    @PostMapping(value = "/add/arrival/{arrivalCity}/departure/{departureCity}")
    public FlightDto addFlight(@PathVariable("arrivalCity") String arrivalCity, @PathVariable("departureCity") String departureCity) {
        Flight flight = FlightMapper.mapToFlight(new FlightDto(
                null,
                LocalDateTime.of(2025, 10, 17, 15, 24),
                LocalDateTime.of(2025, 10, 17, 20, 35),
                cityNameDbService.findCityNameByCityName(departureCity),
                cityNameDbService.findCityNameByCityName(arrivalCity)
        ));
        return FlightMapper.mapToFlightDto(flightDbService.save(flight));
    }
}
