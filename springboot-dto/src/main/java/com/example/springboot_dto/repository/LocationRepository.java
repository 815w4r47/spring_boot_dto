package com.example.springboot_dto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springboot_dto.model.Location;

public interface LocationRepository extends JpaRepository<Location, Long> {

}
