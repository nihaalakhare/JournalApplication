package com.trust.journalapplication.repositories;

import com.trust.journalapplication.entities.ConfigEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface ConfigRepository extends JpaRepository<ConfigEntity, String> {

}
