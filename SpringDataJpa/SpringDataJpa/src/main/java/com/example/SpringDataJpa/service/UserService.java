package com.example.SpringDataJpa.service;

import com.example.SpringDataJpa.dto.CreateUserDto;
import com.example.SpringDataJpa.dto.UserDto;
import com.example.SpringDataJpa.entities.User;
import com.example.SpringDataJpa.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public UserDto saveUser(CreateUserDto createUserDto) {
        // instead of doing like this we can use mapper also
        User user = new User();
        user.setEmail(createUserDto.getEmail());
        user.setName(createUserDto.getName());

//        Params: entity – the entity to save, must not be null.
//        Returns: the saved entity.
        User saveUser = this.userRepository.save(user);  //save needs User entity

        return new UserDto(saveUser.getId(),saveUser.getName(),saveUser.getEmail());
    }

    public List<UserDto> getUsers() {
        List<User> users = this.userRepository.findAll();
        List<UserDto> userDtoList = new ArrayList<>();
        for(User user:users){
            UserDto userDto = new UserDto(user.getId(), user.getName(), user.getEmail());
            userDtoList.add(userDto);
        }
        return userDtoList;

    }

    public UserDto getUserById(Long id) {
        User user = this.userRepository.findById(id).orElseThrow();
        return new UserDto(user.getId(), user.getName(), user.getEmail());
    }


    public void deleteUserById(Long id) {
        this.userRepository.deleteById(id);
    }

    @Transactional
    public UserDto patchUser(Long id, CreateUserDto patchUserDto) {
        User user = this.userRepository.findById(id).orElseThrow();
        if(patchUserDto.getName()!=null){
            user.setName(patchUserDto.getName());
        }
        if(patchUserDto.getEmail()!=null){
            user.setEmail(patchUserDto.getEmail());
        }
        //no save()
        return new UserDto(user.getId(), user.getName(), user.getEmail());
    }

    @Transactional  //to make persistence context active to track objects and do dirty checking, no save() needed here
    public UserDto updateUser(Long id, CreateUserDto updateUserDto) {
        User user = this.userRepository.findById(id).orElseThrow();
        user.setName(updateUserDto.getName());
        user.setEmail(updateUserDto.getEmail());
        // no save()
        return new UserDto(user.getId(), user.getName(), user.getEmail());
    }

    public List<UserDto> getUsersPaginated(int page, int pageSize, String direction, String sortBy) {
        Sort sort;
        sort = direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, pageSize, sort);
        Page<User> userPage = this.userRepository.findAll(pageable);

        List<UserDto> userDtoList = new ArrayList<>();

        userPage.forEach(user -> userDtoList.add(new UserDto(user.getId(), user.getName(), user.getEmail())));

        return userDtoList;
    }
}
