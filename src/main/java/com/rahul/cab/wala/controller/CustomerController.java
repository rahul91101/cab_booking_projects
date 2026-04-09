package com.rahul.cab.wala.controller;

import com.rahul.cab.wala.Enum.Gender;
import com.rahul.cab.wala.dto.request.CustomerRequest;
import com.rahul.cab.wala.dto.response.CustomerResponse;
import com.rahul.cab.wala.model.Customer;
import com.rahul.cab.wala.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    CustomerService customerService;

   @PostMapping("/add")
    public CustomerResponse addCustomer(@RequestBody CustomerRequest customerResponse){
      return customerService.addCustomer(customerResponse);
    }


    @GetMapping("/get/customer-id/{id}")
    public CustomerResponse getCustomer(@PathVariable("id") int customerId){
       return customerService.getCustomer(customerId);
    }

   @GetMapping("get/gender/{gender}")
    public List<CustomerResponse> getAllByGender(@PathVariable("gender") Gender gender){
    return customerService.getAllByGender(gender);

   }

    @GetMapping("/get")
    public List<CustomerResponse> getALlBYGenderAndAge(@RequestParam("gender") Gender gender, @RequestParam("age") int age){
            return customerService.getAllByGenderAndAge(gender, age) ;

    }


}

