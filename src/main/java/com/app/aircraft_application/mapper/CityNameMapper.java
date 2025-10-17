package com.app.aircraft_application.mapper;

import com.app.aircraft_application.domain.CityName;
import com.app.aircraft_application.domain.dto.CityNameDto;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CityNameMapper {
    public static CityName mapToCityName(CityNameDto cityNameDto) {
        return new CityName(
                cityNameDto.getCityId(),
                cityNameDto.getCityName(),
                cityNameDto.getPostcode()
        );
    }

    public static CityNameDto mapToCityNameDto(CityName cityName) {
        return new CityNameDto(
                cityName.getCityId(),
                cityName.getCityName(),
                cityName.getPostcode()
        );
    }

    public static List<CityNameDto> mapToCityNameDtoList(List<CityName> cityNames) {
        return cityNames.stream()
                .map(CityNameMapper::mapToCityNameDto)
                .toList();
    }
}