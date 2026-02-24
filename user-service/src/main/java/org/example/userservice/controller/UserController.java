package org.example.userservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.userservice.model.User;
import org.example.userservice.model.UserDto;
import org.example.userservice.repository.UserRepository;
import org.example.userservice.services.UserService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    private final UserService userService;

    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    @CacheEvict(value = "allUsers", allEntries = true) // khi cache dữ liệu thì sẽ xóa toàn bộ cache, và tạo ra dữ liệu cache mới
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

//    @GetMapping
//    public List<User> getAllUsers() {
//        return userRepository.findAll();
//    }

    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return new UserDto(user.getId(), user.getName(), user.getEmail());
    }
}
