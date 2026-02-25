package com.weatherapi.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Sort;
import com.weatherapi.dto.TemperatureStats;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.weatherapi.entity.Weather;
import com.weatherapi.repository.WeatherRepository;
import com.weatherapi.service.TemperatureStatsService;
import com.weatherapi.service.WeatherService;

@RestController
@RequestMapping("/api/weather")
public class Controller {
	private final WeatherService service;
    private final WeatherRepository repo;
    private final TemperatureStatsService statsService;

    public Controller(
            WeatherService service,
            WeatherRepository repo,
            TemperatureStatsService statsService) {
        this.service = service;
        this.repo = repo;
        this.statsService = statsService;
    }

    @PostMapping("/upload")
    public String upload(@RequestParam MultipartFile file) {
        service.uploadCsv(file);
        return "CSV uploaded successfully";
    }

    @GetMapping("/date")
    public List<Weather> byDate(@RequestParam LocalDate date) {
        return service.getByDate(date);
    }

    @GetMapping("/month")
    public List<Weather> byMonth(
            @RequestParam int year,
            @RequestParam int month,
            @RequestParam(defaultValue = "temperature") String sortBy,
            @RequestParam(defaultValue = "asc") String order) {

        return service.getByMonth(year, month, sortBy, order);
    }

    @GetMapping("/stats")
    public Map<Integer, TemperatureStats> yearlyStats(
            @RequestParam int year) {

        Map<Integer, TemperatureStats> map = new HashMap<>();

        for (int m = 1; m <= 12; m++) {
            LocalDate start = LocalDate.of(year, m, 1);
            LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

            List<Double> temps = repo
                .findByDateBetween(start, end, Sort.unsorted())
                .stream()
                .map(Weather::getTemperature)
                .toList();

            if (!temps.isEmpty()) {
                map.put(m, statsService.calculate(temps));
            }
        }
        return map;
    }
}


