package com.example.RestDemo.controller;

import com.example.RestDemo.dto.CreateUserDto;
import com.example.RestDemo.dto.UserDto;
import com.example.RestDemo.service.UserService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")  // not mandatory to write here but better to write here instead of writing endpoints again and again with methods
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserDto> getAllUsers(){
        return this.userService.getAllUsers();
    }

    // Returns only data
//    @GetMapping("/{id}")
//    public UserDto getUserById(@PathVariable Long id){
//        return this.userService.getUserById(id);
//    }

    // To return response and status code
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable String id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.userService.getUserById(id));
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody CreateUserDto createUserDto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(this.userService.createUser(createUserDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@RequestBody CreateUserDto updateUserDto, @PathVariable String id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.userService.updateUser(updateUserDto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable String id){
        this.userService.deleteUserById(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}
