package com.example.demo.Schedular;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.Cache.WeatherCache;

@Component
@EnableScheduling
public class WeatherSchedular {
	@Autowired
	WeatherCache ws;
	
	@Scheduled(fixedDelay = 20,initialDelay = 20,timeUnit = TimeUnit.SECONDS)
	public void run() {
		ws.clearChche();
		ws.fatchAllDataFromDB();
		
	}

}
