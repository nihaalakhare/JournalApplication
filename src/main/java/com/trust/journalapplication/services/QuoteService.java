package com.trust.journalapplication.services;

import com.trust.journalapplication.apiResponse.QuotesReponse;
import com.trust.journalapplication.apiResponse.WeatherResponse;
import com.trust.journalapplication.cache.AppCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import static com.trust.journalapplication.constants.Placeholders.QuoteUrl;

@Service
public class QuoteService {

//    @Value("${quote.api.url}")
//    private String url;

    @Autowired
    private AppCache AppCache;


    private final RestTemplate restTemplate;

    public QuoteService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public QuotesReponse getQuote() {
        ResponseEntity<QuotesReponse[]> responseEntity = restTemplate.exchange(AppCache.appCache.get(QuoteUrl), HttpMethod.GET, null, QuotesReponse[].class);
        QuotesReponse quotesResponse = responseEntity.getBody()[0];
        return quotesResponse;

    }
}
