package com.example.springboot_dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.springboot_dto.model.Location;
import com.example.springboot_dto.model.User;
import com.example.springboot_dto.repository.LocationRepository;
import com.example.springboot_dto.repository.UserRepository;

@SpringBootApplication
public class SpringbootDtoApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootDtoApplication.class, args);
	}
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private LocationRepository locationRepository;
	
	@Override
	public void run(String... args) throws Exception {
		
		Location location = new Location();
		location.setPlace("Worcestershire");
		location.setDescription("Worcestershire is a city");
		location.setLatitude(52.18);
		location.setLongitude(-2.21);
		
		locationRepository.save(location);
		
		User user1 = new User();
		user1.setFirstName("John");
		user1.setLastName("Doe");
		user1.setEmail("random@ran.dom");
		user1.setPassword("password@123");
		user1.setLocation(location);
		
		userRepository.save(user1);
		
		User user2 = new User();
		user2.setFirstName("Jane");
		user2.setLastName("Doe");
		user2.setEmail("random2@ran.dom");
		user2.setPassword("password@123");
		user2.setLocation(location);
		
		userRepository.save(user2);
		
	}

}
