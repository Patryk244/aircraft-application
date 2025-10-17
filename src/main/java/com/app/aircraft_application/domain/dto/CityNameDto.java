package com.app.aircraft_application.domain.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@AllArgsConstructor
public class CityNameDto {
    private Long cityId;
    @Size(min = 2, max = 50, message = "The location must be between 2 and 50 characters long.")
    private String cityName;
    @NotBlank
    @Pattern(regexp = "\\d{2}-\\d{3}", message = "Postcode is invalid!")
    private String postcode;
}