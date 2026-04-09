package com.rahul.cab.wala.transformer;

import com.rahul.cab.wala.dto.request.CustomerRequest;
import com.rahul.cab.wala.dto.response.CustomerResponse;
import com.rahul.cab.wala.model.Customer;

public class CustomerTransformer {

    public  static Customer customerRequestToCustomer(CustomerRequest customerRequest) {
//        Customer customer = new Customer();
//        customer.setName(customerRequest.getName());
//        customer.setAge(customerRequest.getAge());
//        customer.setEmailId(customerRequest.getEmailId());
//        customer.setGender(customerRequest.getGender());
 // do the same thing using builder() just mention @builder in the  customer entity class.
        Customer customer=Customer.builder()
                .name(customerRequest.getName())
                .age(customerRequest.getAge())
                .emailId(customerRequest.getEmailId())
                .gender(customerRequest.getGender())
                .build();
        return customer;
    }


    public static CustomerResponse customerToCustomerResponse(Customer customer){
//        CustomerResponse customerResponse= new CustomerResponse();
//        customerResponse.setName(customer.getName());
//        customerResponse.setAge(customer.getAge());
//        customerResponse.setEmailId(customer.getEmailId());
        // similaly for this mark @ builder in CustomerResponse class

       CustomerResponse customerResponse= CustomerResponse.builder()
                .name(customer.getName())
                .age(customer.getAge())
                .emailId(customer.getEmailId())
                .build();


        return customerResponse;
    }
}
