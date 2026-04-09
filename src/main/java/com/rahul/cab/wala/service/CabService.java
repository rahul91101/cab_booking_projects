package com.rahul.cab.wala.service;

import com.rahul.cab.wala.dto.request.CabRequest;
import com.rahul.cab.wala.dto.response.CabResponse;
import com.rahul.cab.wala.exception.DriverNotFoundException;
import com.rahul.cab.wala.model.Cab;
import com.rahul.cab.wala.model.Driver;
import com.rahul.cab.wala.repository.DriverRepository;
import com.rahul.cab.wala.transformer.CabTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CabService {
    @Autowired
    DriverRepository driverRepository;
    public CabResponse registerCab(CabRequest cabRequest, int driverId) {

        Optional<Driver> optionalDriver=driverRepository.findById((driverId));
           if(optionalDriver.isEmpty()){
               throw new DriverNotFoundException("Invalid Driver Id");
           }
          Driver driver= optionalDriver.get();
           Cab cab= CabTransformer.cabRequestToCab(cabRequest);
//           this cab belongs to this driver so
        driver.setCab(cab);
        Driver savedDriver= driverRepository.save(driver);   // it saves both driver and cab
        return CabTransformer.cabTOCabResponse(savedDriver.getCab(),savedDriver);
    }
}
