package com.weatherapi.util;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.opencsv.CSVReader;
import com.weatherapi.entity.Weather;

import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class CsvWeather {
 public List<Weather>parse(MultipartFile file){
	 List <Weather> list= new ArrayList<>();
	 
	 try(CSVReader reader= new CSVReader(new InputStreamReader(file.getInputStream()))){
		 String[] row;
		 reader.readNext();
		 while((row=reader.readNext())!=null) {
			 Weather data=new Weather();
			 data.setDate(LocalDate.parse(row[0]));
			 data.setTemperature(Double.parseDouble(row[1]));
			 data.setHumidity(Double.parseDouble(row[1]));
			 data.setPressure(Double.parseDouble(row[3]));
			 data.setHeatIndex(Double.parseDouble(row[4]));
			 data.setWeatherCondition(row[5]);
			 list.add(data);
			 
		 }
		 
	 }catch (Exception e) {
		 throw new RuntimeException("CSV parsing failed");
	 }return list;
	 }
	 
 }

