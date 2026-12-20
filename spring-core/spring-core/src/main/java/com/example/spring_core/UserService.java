package com.example.spring_core;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    Database database;
    Configurations configurations;

    // Error in Database object passed in constructor when two database classes are having annotation as @Component
    /*    Could not autowire. There is more than one bean of 'Database' type.
    Beans:
    mySQLDatabase (MySQLDatabase.java)
    postgresDatabase (PostgresDatabase.java)

    spring will not know which database we want to use
    */

//    public UserService(Database database){
//        this.database = database;
//    }

    // Method-1(Using @Qualifier(object name) -  to solve this error
    // this method not recommended as if switching db need to change code and deploy again
//    public UserService(@Qualifier("postgresDatabase") Database database){
//        this.database = database;
//    }

    // Method-2 (using @Primary for one implementation if it is default and others are rarely used)
//    public UserService(Database database){
//        this.database = database;
//    }

    //Method-3 (using spring profiles - but problem if need to switch db in same env that will need code change)
//    public UserService(Database database){
//        this.database = database;
//    }

    //Method-4 (using @ConditionalOnProperty(name,havingValue) (best) (no code change even if need to switch db in same env)
    public UserService(Database database, Configurations configurations){
        this.database = database;
        this.configurations = configurations;
    }

    //Configurations
    // Method-1 using @Value
    @Value("${db.type}")
    private String dbType;
    //Method-2 check configurations class

    public void saveUser(String user){
        System.out.println("UserService is saving user: " + user);
        System.out.println("DBType: " + dbType);
        System.out.println("DBType2: " + configurations.getType2());
        database.save(user);
    }
}
