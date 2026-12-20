package com.example.RestDemo.dto;

// this class is created because we dont want to client to send user id in request body so we cannot directly use UserDto in post mapping parameter
public class CreateUserDto {
    private String name;
    private String email;

    public CreateUserDto(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
