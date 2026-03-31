package com.oyo.hotel_booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.oyo.hotel_booking.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long>{

}
