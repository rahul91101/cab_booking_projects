package com.rahul.cab.wala.dto.request;

import com.rahul.cab.wala.Enum.TripStatus;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Data
public class BookingRequest {
    String pickup;
    String destination;
    double tripDistanceInKm;

}
