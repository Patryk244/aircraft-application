package com.app.aircraft_application.domain.dto;

import com.app.aircraft_application.domain.CityName;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class FlightDto {
    private Long flightId;
    @FutureOrPresent(message = "Time must be future of present")
    private LocalDateTime departureTime;
    @FutureOrPresent(message = "Time must be future of present")
    private LocalDateTime arrivalTime;
    @Size(min = 3, max = 50, message = "The departure city must be between 3 and 50 characters long.")
    private CityName departureCity;
    @Size(min = 3, max = 50, message = "The arrival city must be between 3 and 50 characters long.")
    private CityName arrivalCity;
}