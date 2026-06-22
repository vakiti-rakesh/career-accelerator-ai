package com.rakesh.careeraccelerator.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rakesh.careeraccelerator.dto.UserDTO;
import com.rakesh.careeraccelerator.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(
            UserService userService) {

        this.userService = userService;
    }

    @PostMapping
    public UserDTO createUser(
            @Valid
            @RequestBody UserDTO dto) {

        return userService.createUser(dto);
    }

    @GetMapping
    public List<UserDTO> getAllUsers() {

        return userService.getAllUsers();
    }
    @GetMapping("/{id}")
public UserDTO getUserById(
        @PathVariable Long id) {

    return userService.getUserById(id);
}
@PutMapping("/{id}")
public UserDTO updateUser(
        @PathVariable Long id,
        @Valid
        @RequestBody UserDTO dto) {

    return userService.updateUser(id, dto);
}
@DeleteMapping("/{id}")
public String deleteUser(
        @PathVariable Long id) {

    userService.deleteUser(id);

    return "User deleted successfully";
}
}