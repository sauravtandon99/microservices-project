package com.oyo.hotel_booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.oyo.hotel_booking.dto.HotelDto;
import com.oyo.hotel_booking.entity.Hotel;
import com.oyo.hotel_booking.service.HotelService;


@RestController
@RequestMapping("/hotels")
public class HotelController {
    
	
	@Autowired
	private HotelService hotelService;
	
	@PostMapping
	public Hotel addHotel(@RequestBody HotelDto dto) {
		
		Hotel hotel =new Hotel();
		hotel.setName(dto.getName());
		hotel.setLocation(dto.getLocation());
		hotel.setDescription(dto.getDescription());
		return hotelService.saveHotel(hotel);
	}
	@PutMapping
	public HotelDto updateHotel(@PathVariable Long id,
			@RequestBody HotelDto dto) {
		return hotelService.updateHotel(id,dto);
	}
	
	@GetMapping("/{id}")
	public Hotel getHotelById(@PathVariable Long id) {
		return hotelService.getHotelById(id);
	}
	
	@GetMapping("/all")
	public Page<Hotel> getAllHotels( 
		@RequestParam(defaultValue = "0") int page,
		@RequestParam(defaultValue = "5") int size,
		@RequestParam(defaultValue = "id") String sortBy){
		return hotelService.getAllHotels(page,size,sortBy);
	}
	
	@DeleteMapping("/{id}")
	public String deleteHotel(@PathVariable Long id) {
		hotelService.deleteHotel(id);
		return "Hotel deleted sucessfully";
	}
	
}
