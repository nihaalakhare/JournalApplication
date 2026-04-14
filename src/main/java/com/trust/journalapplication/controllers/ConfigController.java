package com.trust.journalapplication.controllers;


import com.trust.journalapplication.entities.ConfigEntity;
import com.trust.journalapplication.entities.User;
import com.trust.journalapplication.services.ConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/config")
@Tag(name = "Configuration", description = "")
public class ConfigController {

    @Autowired
    private ConfigService configService;

    @GetMapping("/getconfig")
    @Operation(summary = "Get All Configurations")
    public ResponseEntity<?> getallconfiguration() {
        List<ConfigEntity> config = configService.getAllConfigs();

        if (!config.isEmpty() && config != null) {
            return new ResponseEntity<>(config, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/create-config")
    @Operation(summary = "Create Configurations")
    public ResponseEntity<ConfigEntity> createJournalEntry(@RequestBody ConfigEntity config) {
        try {
            configService.saveconfig(config);
            return new ResponseEntity<>(config, HttpStatus.CREATED);
        }catch (Exception ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
