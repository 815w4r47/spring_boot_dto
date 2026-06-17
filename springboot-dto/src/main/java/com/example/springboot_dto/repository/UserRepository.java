package com.example.springboot_dto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springboot_dto.model.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
