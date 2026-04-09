package com.rahul.cab.wala.dto.response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class DriverResponse {
    public int driverId;
    private String name;
    private int age;
    private String emailId;
}
