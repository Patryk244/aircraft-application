package com.app.aircraft_application.service.interfaces;

import com.app.aircraft_application.domain.CityName;
import com.app.aircraft_application.domain.dto.CityNameDto;
import java.util.List;

public interface ServiceCityName {
    List<CityNameDto> getCityNames();
    CityName save(CityName cityName);
    void delete(Long cityId);
}