package com.rakesh.careeraccelerator.service.impl;

import com.rakesh.careeraccelerator.dto.UserDTO;
import com.rakesh.careeraccelerator.entity.User;
import com.rakesh.careeraccelerator.exception.UserNotFoundException;
import com.rakesh.careeraccelerator.repository.UserRepository;
import com.rakesh.careeraccelerator.service.UserService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDTO createUser(UserDTO dto) {

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        // BCrypt hashing
        user.setPassword(
                passwordEncoder.encode(
                        dto.getPassword()));

        User savedUser = userRepository.save(user);

        return new UserDTO(
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getPassword()
        );
    }

    @Override
    public List<UserDTO> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> new UserDTO(
                        user.getName(),
                        user.getEmail(),
                        user.getPassword()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: " + id));

        return new UserDTO(
                user.getName(),
                user.getEmail(),
                user.getPassword()
        );
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: " + id));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        dto.getPassword()));

        User updatedUser = userRepository.save(user);

        return new UserDTO(
                updatedUser.getName(),
                updatedUser.getEmail(),
                updatedUser.getPassword()
        );
    }

    @Override
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id: " + id));

        userRepository.delete(user);
    }
}