package com.app.aircraft_application.mapper;

import com.app.aircraft_application.domain.Flight;
import com.app.aircraft_application.domain.dto.FlightDto;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FlightMapper {
    public static Flight mapToFlight(FlightDto flightDto) {
        return new Flight(
                flightDto.getFlightId(),
                flightDto.getDepartureTime(),
                flightDto.getArrivalTime(),
                flightDto.getDepartureCity(),
                flightDto.getDepartureCity()
        );
    }

    public static FlightDto mapToFlightDto(Flight flight) {
        return new FlightDto(
                flight.getFlightId(),
                flight.getDepartureTime(),
                flight.getArrivalTime(),
                flight.getDepartureCity(),
                flight.getDepartureCity()
        );
    }

    public static List<FlightDto> mapToFlightDtoList(List<Flight> flights) {
        return flights.stream()
                .map(FlightMapper::mapToFlightDto)
                .toList();
    }
}