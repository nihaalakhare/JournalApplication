package com.trust.journalapplication.entities;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

@Entity
//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Table(name = "config")
@Data
@NoArgsConstructor
public class ConfigEntity {

    @Id
    @UuidGenerator
    private String id;

    @Column(name = "config_key",unique = true, nullable = false)
    private String key;

    @Column(name = "config_value",unique = true, nullable = false)
    private String value;


}
