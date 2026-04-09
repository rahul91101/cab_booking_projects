package com.rahul.cab.wala.transformer;

import com.rahul.cab.wala.dto.request.CabRequest;
import com.rahul.cab.wala.dto.response.CabResponse;
import com.rahul.cab.wala.model.Cab;
import com.rahul.cab.wala.model.Driver;

public class CabTransformer {

    public static Cab cabRequestToCab(CabRequest cabrequest){
        return Cab.builder()
                .cabNumber(cabrequest.getCabNumber())
                .cabModel(cabrequest.getCabModel())
                .perKmRate(cabrequest.getPerKmRate())
                .available(true)
        .build();
    }


    public static CabResponse cabTOCabResponse(Cab cab, Driver driver){
        return CabResponse.builder()
                .cabNumber(cab.getCabNumber())
                .cabModel(cab.getCabModel())
                .perKmRate(cab.getPerKmRate())
                .available(true)
                .driver(DriverTransformer.driverToDriverResponse(driver))
                .build();
    }
}
