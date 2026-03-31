package com.oyo.user_service.external.services;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.oyo.hotel_booking.entity.Hotel;
import com.oyo.user_service.dto.HotelDto;

@FeignClient(name = "HOTEL-SERVICE",fallback = HotelServiceFallback.class)
public interface HotelService {

	@GetMapping("/hotels/{id}")
	HotelDto getHotel(@PathVariable("id") Long  id);
}
