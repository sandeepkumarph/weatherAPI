package com.weatherapi.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.weatherapi.entity.Weather;

@Repository
public interface WeatherRepository extends JpaRepository<Weather, Long> {

    List<Weather> findByDate(LocalDate date);

    List<Weather> findByDateBetween(
            LocalDate start,
            LocalDate end,
            Sort sort
    );
}