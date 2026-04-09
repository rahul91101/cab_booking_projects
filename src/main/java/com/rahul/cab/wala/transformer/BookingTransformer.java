package com.rahul.cab.wala.transformer;

import com.rahul.cab.wala.Enum.TripStatus;
import com.rahul.cab.wala.dto.request.BookingRequest;
import com.rahul.cab.wala.dto.response.BookingResponse;
import com.rahul.cab.wala.model.Booking;
import com.rahul.cab.wala.model.Cab;
import com.rahul.cab.wala.model.Customer;
import com.rahul.cab.wala.model.Driver;

public class BookingTransformer {

    public  static Booking bookingRequestToBooking(BookingRequest bookingRequest,double perKmRate){
        return Booking.builder()
                .pickup(bookingRequest.getPickup())
                .destination(bookingRequest.getDestination())
                .tripDistanceInKm(bookingRequest.getTripDistanceInKm())
                .tripStatus(TripStatus.REQUESTED)
                .billAmount(bookingRequest.getTripDistanceInKm()*perKmRate)
                .build();



    }

    public static BookingResponse bookingToBookingResponse(Booking booking,Customer customer, Cab cab, Driver driver){
        return BookingResponse.builder()
                .pickup(booking.getPickup())
                .destination(booking.getDestination())
                .tripDistanceInKm(booking.getTripDistanceInKm())
                .tripStatus(booking.getTripStatus())
                .billAmount(booking.getBillAmount())
                .bookedAt((booking.getBookedAt()))
                .lastUpdateAt(booking.getLastUpdateAt())
                .customer(CustomerTransformer.customerToCustomerResponse(customer))
                .cab(CabTransformer.cabTOCabResponse(cab,driver))
                   .build();

    }
}
