package com.rahul.cab.wala.service;

import com.rahul.cab.wala.Enum.Gender;
import com.rahul.cab.wala.dto.request.CustomerRequest;
import com.rahul.cab.wala.dto.response.CustomerResponse;
import com.rahul.cab.wala.exception.CustomerNotFoundException;
import com.rahul.cab.wala.model.Customer;
import com.rahul.cab.wala.repository.CustomerRepository;
import com.rahul.cab.wala.transformer.CustomerTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;




    public CustomerResponse addCustomer(CustomerRequest customerRequest) {
        // RwquestDTO to Entity

        Customer customer = CustomerTransformer.customerRequestToCustomer(customerRequest);
        //{  this code is replaced by transformers for converting dto to entity.
//        Customer customer = new Customer();
//        customer.setName(customerRequest.getName());
//        customer.setAge(customerRequest.getAge());
//        customer.setEmailId(customerRequest.getEmailId());
//        customer.setGender(customerRequest.getGender());
    //}

       Customer savedCustomer=customerRepository.save(customer);
      //  we have to return CustomerResponse not the entity so convert it.
//        CustomerResponse customerResponse= new CustomerResponse();
//        customerResponse.setName(savedCustomer.getName());
//        customerResponse.setAge(savedCustomer.getAge());
//        customerResponse.setEmailId(savedCustomer.getEmailId());
//        return customerResponse;

        return CustomerTransformer.customerToCustomerResponse(savedCustomer);
    }


    public CustomerResponse getCustomer( int customerId){
        Optional<Customer> optionalcustomer = customerRepository.findById(customerId);
        if(optionalcustomer.isEmpty()){
            throw new CustomerNotFoundException("Invalid Customer Id");
        }
       Customer savedCustomer=optionalcustomer.get();

        // entity to response DTO
//         CustomerResponse customerResponse= new CustomerResponse();
//        customerResponse.setName(savedCustomer.getName());
//        customerResponse.setAge(savedCustomer.getAge());
//        customerResponse.setEmailId(savedCustomer.getEmailId());
        return CustomerTransformer.customerToCustomerResponse(savedCustomer);



    }

    public List<CustomerResponse>getAllByGender(Gender gender){
       List<Customer>customers= customerRepository.findByGender(gender);

       //entity to response dto
        List<CustomerResponse>customerResponses=new ArrayList<>();
        for(Customer customer:customers){
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(customer));
        }
        return customerResponses;
    }



    public List<CustomerResponse> getAllByGenderAndAge(Gender gender, int age) {
        List<Customer>customers=customerRepository.findByGenderAndAge(gender,age);

        List<CustomerResponse>customerResponses=new ArrayList<>();
        for(Customer customer:customers){
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(customer));
        }
        return customerResponses;
    }
}



