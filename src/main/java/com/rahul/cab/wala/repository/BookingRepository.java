package com.rahul.cab.wala.repository;

import com.rahul.cab.wala.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking,Integer> {
}
