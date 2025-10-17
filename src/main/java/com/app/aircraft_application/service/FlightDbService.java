package com.app.aircraft_application.service;

import com.app.aircraft_application.domain.Flight;
import com.app.aircraft_application.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightDbService {
    private final FlightRepository flightRepository;
    public List<Flight> findAll() {
        return flightRepository.findAll();
    }

    public Flight save(Flight flight) {
        return flightRepository.save(flight);
    }
}