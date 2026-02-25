package com.weatherapi.service;

import java.util.Collections;
import java.util.List;

import com.weatherapi.dto.TemperatureStats;

public class TemperatureStatsService {
	   public TemperatureStats calculate(List<Double> temps) {
	        Collections.sort(temps);
	        int n = temps.size();

	        double min = temps.get(0);
	        double max = temps.get(n - 1);
	        double median = (n % 2 == 0)
	                ? (temps.get(n/2) + temps.get(n/2 - 1)) / 2
	                : temps.get(n/2);

	        return new TemperatureStats(min, median, max);
	    }
}
