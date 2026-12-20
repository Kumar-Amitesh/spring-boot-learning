package com.example.spring_core;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
//@Profile("dev")
@ConditionalOnProperty(name = "db.type",havingValue = "mysql")
public class MySQLDatabase implements Database{

    @Override
    public void save(String user) {
        System.out.println("MySQLDatabase is saving user");
    }
}
