package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Cache.WeatherCache;
import com.example.demo.Entity.Weather;
import com.example.demo.Repository.WeatherRepo;

@Service
public class WeatherServiceImpl implements WeatherService {

	@Autowired
	WeatherRepo wr;
	WeatherCache wc = new WeatherCache();

	@Override
	public void saveWeatherDetails(Weather w) {
		wr.save(w);
	}

	@Override
	public Weather getWeathrDetails(int id) {
		if(wc.checkDataInDb(id)) 
		{
			return wc.getDataFromCache(id);
		}
		System.out.println("Data Fetching From DB");
		Weather w = wr.findById(id).get();
		wc.storeData(w);
		return w;

    }	
}
