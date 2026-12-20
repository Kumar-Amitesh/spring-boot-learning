package com.example.RestDemo.service;

import com.example.RestDemo.dto.CreateUserDto;
import com.example.RestDemo.dto.UserDto;
import com.example.RestDemo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto> getAllUsers(){
        return this.userRepository.findAll();
    }

    public UserDto getUserById(String id){
        return this.userRepository.findUserById(id);
    }

    public UserDto createUser(CreateUserDto createUserDto) {
        return this.userRepository.save(createUserDto);
    }

    public UserDto updateUser(CreateUserDto updateUserDto, String id) {
        if(this.userRepository.findUserById(id)==null){
            return null;
        }
        return this.userRepository.update(updateUserDto, id);
    }

    public void deleteUserById(String id) {
        this.userRepository.deleteUserById(id);
    }
}
