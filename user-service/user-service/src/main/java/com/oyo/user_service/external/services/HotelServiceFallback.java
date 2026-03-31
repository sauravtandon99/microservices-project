package com.oyo.user_service.external.services;

import org.springframework.stereotype.Component;

import com.oyo.user_service.dto.HotelDto;

@Component
public class HotelServiceFallback implements HotelService{
	
	@Override
	public HotelDto getHotel(Long id) {
	HotelDto hotel =new HotelDto();
	hotel.setName("Hotel not avaiable");
	hotel.setLocation("Service down");
	return hotel;

}
}