package com.app.aircraft_application.service;

import com.app.aircraft_application.controller.ownExceptions.CityNameNotFound;
import com.app.aircraft_application.domain.CityName;
import com.app.aircraft_application.domain.dto.CityNameDto;
import com.app.aircraft_application.mapper.CityNameMapper;
import com.app.aircraft_application.repository.CityNameRepository;
import com.app.aircraft_application.service.interfaces.ServiceCityName;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CityNameDbService implements ServiceCityName {
    private final CityNameRepository cityNameRepository;

    @Override
    public List<CityNameDto> getCityNames() {
        return CityNameMapper.mapToCityNameDtoList(cityNameRepository.findAll());
    }

    @Override
    public CityName save(CityName cityName) {
        return cityNameRepository.save(cityName);
    }

    @Override
    public void delete(Long cityId) {
        cityNameRepository.deleteById(cityId);
    }

    public CityName findCityNameByCityName(String cityName) {
        CityName searchingCity = cityNameRepository.findCityNameByCityName(cityName);
        if (searchingCity == null) {
            throw new CityNameNotFound();
        }
        return cityNameRepository.findCityNameByCityName(cityName);
    }
}
