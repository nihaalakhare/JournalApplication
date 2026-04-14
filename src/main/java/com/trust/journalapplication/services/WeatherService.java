package com.trust.journalapplication.services;

import com.trust.journalapplication.apiResponse.WeatherResponse;

import com.trust.journalapplication.cache.AppCache;
import com.trust.journalapplication.constants.Placeholders;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import static com.trust.journalapplication.constants.Placeholders.*;

@Slf4j
@Service
public class WeatherService {

//    @Value("${weather.api.key}")
//    private String API_KEY;
//
//    @Value("${weather.api.url}")
//    private String API ;

    @Autowired
    private AppCache AppCache;

    @Autowired
    private RedisService redisService;

    private final  RestTemplate restTemplate;

    public WeatherService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public  WeatherResponse getWeatherForCity(String city) {
        WeatherResponse weatherResponse = redisService.get("weather_of_" + city, WeatherResponse.class);
//        log.info(weatherResponse.toString());
        if (weatherResponse != null) {
            log.info(weatherResponse.toString());
            return weatherResponse;
        }else {
            String FinalApi = UriComponentsBuilder.fromHttpUrl(AppCache.appCache.get(WeatherUrl)).queryParam(Placeholders.AccessKey, AppCache.appCache.get(WeatherKey)).queryParam(Query, city).toUriString();
            ResponseEntity<WeatherResponse> responseEntity = restTemplate.exchange(FinalApi, HttpMethod.GET, null, WeatherResponse.class);
            WeatherResponse body = responseEntity.getBody();
            if(body != null) {
                redisService.set("weather_of_" + city, body, 300l);
                log.info(body.toString());
            }
            return body;
        }
    }
}
