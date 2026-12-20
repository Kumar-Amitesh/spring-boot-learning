package com.example.RestDemo.repository;

import com.example.RestDemo.dto.CreateUserDto;
import com.example.RestDemo.dto.UserDto;
import org.apache.catalina.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Repository
public class UserRepository {
    List<UserDto> users = new ArrayList<>();

    public UserRepository() {
        users.add(new UserDto("Aniket@Test.com", "Aniket", UUID.randomUUID().toString()));
        users.add(new UserDto("Ankit@Test.com", "Ankit", UUID.randomUUID().toString()));
        users.add(new UserDto("Nikita@Test.com", "Nikita", UUID.randomUUID().toString()));
    }

    public List<UserDto> findAll(){
        return this.users;
    }

    public UserDto findUserById(String id){
        for(UserDto user: users){
            if(Objects.equals(user.getId(), id)){
                return user;
            }
        }
        return null;
    }

    public UserDto save(CreateUserDto createUserDto) {
        UserDto user = new UserDto(createUserDto.getEmail(), createUserDto.getName(), UUID.randomUUID().toString());
        users.add(user);
        return user;
    }

    public UserDto update(CreateUserDto updateUserDto, String id) {
        for(UserDto user: users){
            if(user.getId().equals(id)){
                user.setEmail(updateUserDto.getEmail());
                user.setName(updateUserDto.getName());
            }
            return user;
        }
        return null;
    }

    public void deleteUserById(String id) {
        users.removeIf(userDto -> userDto.getId().equals(id));
    }
}
