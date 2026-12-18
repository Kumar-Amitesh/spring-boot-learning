package com.example.loose_coupling;

public class PostgresDatabase implements Database{
    @Override
    public void save(String user) {
        System.out.println("PostgresDatabase is saving user");
    }
}
