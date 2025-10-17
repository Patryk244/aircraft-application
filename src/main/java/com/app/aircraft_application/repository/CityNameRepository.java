package com.app.aircraft_application.repository;

import com.app.aircraft_application.domain.CityName;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CityNameRepository extends CrudRepository<CityName, Long> {
    List<CityName> findAll();
    CityName findCityNameByCityName(String cityName);
}