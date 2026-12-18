package com.example.loose_coupling;

public class UserService {
    //tight coupling
    // if need to change db then again we need to create new object
    // not scalable, issues in testing
    // user service should not depend on db and how it is created

//    MySQLDatabse mySQLDatabse = new MySQLDatabse();
//    public void saveUser (String user){
//        System.out.println("UserService is saving user.");
//        mySQLDatabse.saveToDB(user);
//    }

    // to achieve loose coupling we will use interface
    // now loosley coupled - easy change, easy testing
    Database database;
    public UserService(Database database){
        this.database = database;
    }
    public void saveUser(String user){
        System.out.println("UserService is saving user");
        database.save(user);
    }
}
