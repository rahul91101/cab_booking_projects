package com.rahul.cab.wala.model;

import com.rahul.cab.wala.Enum.TripStatus;
import jakarta.persistence.*;

import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder


public class Booking {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long booking_id;
    String pickup;
    String destination;
    double tripDistanceInKm;

    @Enumerated(EnumType.STRING)
    TripStatus tripStatus;
    double billAmount;

    @CreationTimestamp
    Date bookedAt;

    @UpdateTimestamp
    Date lastUpdateAt;








}

