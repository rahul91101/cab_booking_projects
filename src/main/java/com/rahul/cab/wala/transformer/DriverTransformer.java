package com.rahul.cab.wala.transformer;


import com.rahul.cab.wala.dto.request.DriverRequest;
import com.rahul.cab.wala.dto.response.DriverResponse;

import com.rahul.cab.wala.model.Driver;

public class DriverTransformer {


    public static Driver driverRequestToDriver(DriverRequest driverRequest){
          return Driver.builder()
                .name(driverRequest.getName())
                .age(driverRequest.getAge())
                .emailId(driverRequest.getEmailId())
                .build();


    }

    public static DriverResponse driverToDriverResponse(Driver driver){
        return DriverResponse.builder()
                .name(driver.getName())
                .age(driver.getAge())
                .emailId(driver.getEmailId())
                .build();

    }
}
