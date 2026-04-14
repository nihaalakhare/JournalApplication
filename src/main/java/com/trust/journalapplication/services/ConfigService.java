package com.trust.journalapplication.services;

import com.trust.journalapplication.entities.ConfigEntity;
import com.trust.journalapplication.repositories.ConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConfigService {

    @Autowired
    private ConfigRepository configRepository;

    public List<ConfigEntity> getAllConfigs() {
        return configRepository.findAll();
    }

    public ConfigEntity saveconfig(ConfigEntity configEntity) {
        return configRepository.save(configEntity);
    }
}
