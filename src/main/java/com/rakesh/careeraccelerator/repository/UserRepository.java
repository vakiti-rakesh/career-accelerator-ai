package com.rakesh.careeraccelerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rakesh.careeraccelerator.entity.User;

public interface UserRepository
        extends JpaRepository<User,Long> {

 Optional<User> findByEmail(String email);

}