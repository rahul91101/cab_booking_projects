package com.rahul.cab.wala.controller;

import com.rahul.cab.wala.dto.request.CabRequest;
import com.rahul.cab.wala.dto.response.CabResponse;
import com.rahul.cab.wala.repository.CabRepository;
import com.rahul.cab.wala.service.CabService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cab")
public class CabController {
    @Autowired
    CabService cabservice;

    @PostMapping("/register/driver/{driverId}")
    public CabResponse registerCab(@RequestBody CabRequest cabRequest, @PathVariable int driverId ){
        return cabservice.registerCab(cabRequest,driverId);
    }

}
