package com.oyo.user_service.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.oyo.user_service.dto.HotelDto;
import com.oyo.user_service.dto.UserResponse;
import com.oyo.user_service.entity.User;
import com.oyo.user_service.external.services.HotelService;
import com.oyo.user_service.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private HotelService hotelClient; 
	
	public UserResponse getUserById(Long id) {
		User user =userRepository.findById(id)
				.orElseThrow(()->new RuntimeException("User not found"));
		
		HotelDto hotel =hotelClient.getHotel(user.getHotelId());
		
		return UserResponse.builder()
				.id(user.getId()).name(user.getName()).email(user.getEmail())
				.hotel(hotel).build();
	}

	public User saveUser(User user) {
		
		return userRepository.save(user);
	}
	
}
