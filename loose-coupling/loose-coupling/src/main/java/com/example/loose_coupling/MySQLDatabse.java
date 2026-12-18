package com.example.loose_coupling;

public class MySQLDatabse implements Database{
    public void saveToDB(String user){
        System.out.println("MySQLDatabase is saving user");
    }

    @Override
    public void save(String user) {
        System.out.println("MySQLDatabase is saving user");
    }
}
