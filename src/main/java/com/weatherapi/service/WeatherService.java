package com.weatherapi.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.weatherapi.entity.Weather;
import com.weatherapi.repository.WeatherRepository;
import com.weatherapi.util.CsvWeather;

@Service
public class WeatherService {
	private final WeatherRepository repo;
	private final CsvWeather parser;
	public WeatherService(WeatherRepository repo, CsvWeather parser) {
		super();
		this.repo = repo;
		this.parser = parser;
	}
	public void uploadCsv(MultipartFile file) {
		List<Weather> data= parser.parse(file);
		repo.saveAll(data);
		
		
	}
	public List<Weather>getByDate(LocalDate date){
		return repo.findByDate(date);
		
	}
	public List<Weather> getByMonth(
			int year,
			int month,
			String sortBy ,String order){
		LocalDate start=LocalDate.of(year,month,1);
		LocalDate end=start.withDayOfMonth(start.getMonth().length(start.isLeapYear()));
		
		Sort sort=order.equalsIgnoreCase("desc")
				?Sort.by(sortBy).descending()
				:Sort.by(sortBy).ascending();
		 return repo.findByDateBetween(  start, end, sort);
	}
}
