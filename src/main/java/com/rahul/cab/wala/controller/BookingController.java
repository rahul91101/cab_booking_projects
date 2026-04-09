package com.rahul.cab.wala.controller;


import com.rahul.cab.wala.dto.request.BookingRequest;
import com.rahul.cab.wala.dto.response.BookingResponse;
import com.rahul.cab.wala.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    BookingService bookingService;

    @PostMapping("/book/customer/{customerId}")
    public BookingResponse bookCab(@RequestBody BookingRequest bookingRequest, @PathVariable("customerId") int customerId){
        return bookingService.bookCab(bookingRequest,customerId);
    }
}
