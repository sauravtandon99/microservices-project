package com.oyo.hotel_booking.dto;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class HotelDto {

	private Long id;
	private String name;
	private String location;
	private String description;
}
