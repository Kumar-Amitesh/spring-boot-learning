package com.example.spring_core;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

//Method-2 for getting configurations value using @ConfigurationProperties
@Component
@ConfigurationProperties(prefix = "db")
public class Configurations {
    private String type2;


    public String getType2() {
        return type2;
    }

    public void setType2(String type2) {
        this.type2 = type2;
    }
}
