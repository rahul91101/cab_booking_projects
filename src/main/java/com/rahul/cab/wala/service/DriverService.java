package com.rahul.cab.wala.service;

import com.rahul.cab.wala.dto.request.DriverRequest;
import com.rahul.cab.wala.dto.response.DriverResponse;
import com.rahul.cab.wala.model.Driver;
import com.rahul.cab.wala.repository.DriverRepository;
import com.rahul.cab.wala.transformer.DriverTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DriverService {
    @Autowired
    DriverRepository driverRepository;
    public DriverResponse addDriver(DriverRequest driverRequest) {
        Driver driver= DriverTransformer.driverRequestToDriver(driverRequest);
        Driver savedDriver=driverRepository.save(driver);
        return DriverTransformer.driverToDriverResponse(savedDriver);
    }
}
