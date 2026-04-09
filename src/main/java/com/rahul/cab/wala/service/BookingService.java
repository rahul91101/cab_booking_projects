package com.rahul.cab.wala.service;

import com.rahul.cab.wala.dto.request.BookingRequest;
import com.rahul.cab.wala.dto.response.BookingResponse;
import com.rahul.cab.wala.exception.CabUnavailableException;

import com.rahul.cab.wala.exception.CustomerNotFoundException;
import com.rahul.cab.wala.model.Booking;
import com.rahul.cab.wala.model.Cab;
import com.rahul.cab.wala.model.Customer;
import com.rahul.cab.wala.model.Driver;
import com.rahul.cab.wala.repository.BookingRepository;
import com.rahul.cab.wala.repository.CabRepository;
import com.rahul.cab.wala.repository.CustomerRepository;
import com.rahul.cab.wala.repository.DriverRepository;
import com.rahul.cab.wala.transformer.BookingTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookingService {
    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    CabRepository cabRepository;

    @Autowired
    DriverRepository driverRepository;

    public BookingResponse bookCab(BookingRequest bookingRequest, int customerId) {
        Optional<Customer> optionalCustomer=customerRepository.findById(customerId);
        if(optionalCustomer.isEmpty()){
            throw new CustomerNotFoundException("Invalid Customer Id");
        }
        Customer customer=optionalCustomer.get();

        Cab availableCab= cabRepository.getAvailableCabRandomly();

        if(availableCab==null){
            throw new CabUnavailableException("sorry!No cabs available");
        }

        Booking booking= BookingTransformer.bookingRequestToBooking(bookingRequest,availableCab.getPerKmRate());

        Booking savedBooking=bookingRepository.save(booking);

      availableCab.setAvailable(false);


      customer.getBooking().add(savedBooking);

      Driver driver=driverRepository.getDriverByCabId(availableCab.getCabId());
      driver.getBooking().add(savedBooking);

      Customer savedCustomer=customerRepository.save(customer);
      Driver savedDriver=driverRepository.save(driver);
      return BookingTransformer.bookingToBookingResponse(savedBooking,savedCustomer,availableCab,savedDriver);

    }
}
