package com.rahul.cab.wala.dto.response;

import com.rahul.cab.wala.Enum.TripStatus;
import lombok.Builder;
import lombok.Data;


import java.util.Date;
@Data

@Builder

public class BookingResponse {
    String pickup;
    String destination;
    double tripDistanceInKm;
    TripStatus tripStatus;
    double billAmount;


    Date bookedAt;


    Date lastUpdateAt;
    CustomerResponse customer;

    CabResponse cab;
}
