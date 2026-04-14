package com.trust.journalapplication.cache;

import com.trust.journalapplication.entities.ConfigEntity;
import com.trust.journalapplication.repositories.ConfigRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {
    @Autowired
    private ConfigRepository configRepository;

    public Map<String, String> appCache = new HashMap<String, String>();

    @PostConstruct
    public void init(){
        appCache =  new HashMap<>();
        List<ConfigEntity> configJournalEntities = configRepository.findAll();
        for (ConfigEntity configEntity : configJournalEntities) {
            appCache.put(configEntity.getKey(), configEntity.getValue());
        }
    }
    public String get(String key) {
        return appCache.get(key);
    }
}
