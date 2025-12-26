package com.example.demo.Cache;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.example.demo.Entity.Weather;
import com.example.demo.Repository.WeatherRepo;

import jakarta.annotation.PostConstruct;

@Component
public class WeatherCache {

	@Autowired
	WeatherRepo repo;

	Map<Integer, Weather> m = new HashMap<>();

	public void storeData(Weather w) {
		System.out.println("Store The In Data");
		m.put(w.getCityId(), w);
	}
    @PostConstruct
	public void fatchAllDataFromDB() {
		List<Weather> list = repo.findAll();
		System.out.println("Fatch All Data Form DB");
		for(Weather w:list){
			m.put(w.getCityId(), w);
			
		}

	}

	public boolean checkDataInDb(int cityId) {
		System.out.println("Chack Data From Cache	");
		return m.containsKey(cityId);
	}

	public Weather getDataFromCache(int cityId) {
		System.out.println("Get Data From Cache");
		return m.get(cityId);
	}

	public void clearChche() {
		System.out.println("Clear Cache");
		m.clear();
	}

}
