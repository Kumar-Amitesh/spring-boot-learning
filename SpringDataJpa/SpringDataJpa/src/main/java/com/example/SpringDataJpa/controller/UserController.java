package com.example.SpringDataJpa.controller;

import com.example.SpringDataJpa.dto.CreateUserDto;
import com.example.SpringDataJpa.dto.UserDto;
import com.example.SpringDataJpa.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@AllArgsConstructor // to make constructor - Lombok
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody CreateUserDto createUserDto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(this.userService.saveUser(createUserDto));
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getUsers(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.userService.getUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.userService.getUserById(id));
    }

    @GetMapping("/paginated")
    public ResponseEntity<List<UserDto>> getUsersPaginated(@RequestParam int page, @RequestParam int pageSize, @RequestParam(defaultValue = "asc") String direction, @RequestParam(defaultValue = "name") String sortBy){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.userService.getUsersPaginated(page, pageSize, direction, sortBy));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Long id){
        this.userService.deleteUserById(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserDto> patchUser(@PathVariable Long id, @RequestBody CreateUserDto patchUserDto){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.userService.patchUser(id, patchUserDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody CreateUserDto updateUserDto){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.userService.updateUser(id, updateUserDto));
    }

}
