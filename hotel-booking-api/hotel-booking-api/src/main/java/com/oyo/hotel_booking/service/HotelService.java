package com.oyo.hotel_booking.service;

import org.springframework.data.domain.*;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.oyo.hotel_booking.dto.HotelDto;
import com.oyo.hotel_booking.entity.Hotel;
import com.oyo.hotel_booking.exception.ResourceNotFoundException;
import com.oyo.hotel_booking.repository.HotelRepository;

@Service
public class HotelService {
    @Autowired
	private HotelRepository hotelRepository;
    
    public Hotel saveHotel(Hotel hotel) {
    	    return hotelRepository.save(hotel);
    }
    public Page<Hotel> getAllHotels(int page,int size,String sortBy){
    	 Pageable pageable = PageRequest.of(page, size,Sort.by(sortBy));
    	   return hotelRepository.findAll(pageable);
    }
    public Hotel getHotelById(Long id) {
    	return hotelRepository.findById(id).
    			orElseThrow(()->new ResourceNotFoundException("Hotel not found with id :"+ id));
    }
	public HotelDto updateHotel(Long id, HotelDto dto) {
		Hotel hotel =hotelRepository.findById(id).orElseThrow(()->new
				ResourceNotFoundException("Hotel not Found"));
		
		hotel.setName(dto.getName());
		hotel.setLocation(dto.getLocation());
		hotel.setDescription(dto.getDescription());
		
		Hotel updated = hotelRepository.save(hotel);
		
				return convertToDto(updated);
	}
	private HotelDto convertToDto(Hotel hotel) {
		
		HotelDto dto =new HotelDto();
		
		dto.setId(hotel.getId());
		dto.setName(hotel.getName());
		dto.setLocation(hotel.getLocation());
		dto.setDescription(hotel.getDescription());
		return dto;
	}
		public void deleteHotel(Long id) {
			Hotel hotel = hotelRepository.findById(id)
				  .orElseThrow(()-> new
			      ResourceNotFoundException("Hotel not found :"+ id));
			
			hotelRepository.delete(hotel);
		}	
}
