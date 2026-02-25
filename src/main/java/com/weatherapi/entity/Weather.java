package com.weatherapi.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="weather_data")
public class Weather {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private long id;
private LocalDate date;
private double temperature;
private double humidity;
private double pressure;
private double heatIndex;
private String weatherCondition;
public long getId() {
	return id;
}
public void setId(long id) {
	this.id = id;
}
public LocalDate getDate() {
	return date;
}
public void setDate(LocalDate date) {
	this.date = date;
}
public double getTemperature() {
	return temperature;
}
public void setTemperature(double temperature) {
	this.temperature = temperature;
}
public double getHumidity() {
	return humidity;
}
public void setHumidity(double humidity) {
	this.humidity = humidity;
}
public double getPressure() {
	return pressure;
}
public void setPressure(double pressure) {
	this.pressure = pressure;
}
public double getHeatIndex() {
	return heatIndex;
}
public void setHeatIndex(double heatIndex) {
	this.heatIndex = heatIndex;
}
public String getWeatherCondition() {
	return weatherCondition;
}
public void setWeatherCondition(String weatherCondition) {
	this.weatherCondition = weatherCondition;
}



	

}
