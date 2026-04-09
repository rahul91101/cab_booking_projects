package com.rahul.cab.wala.repository;

import com.rahul.cab.wala.Enum.Gender;
import com.rahul.cab.wala.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer> {
    // first parameter will be the table we want to connect with.// second datatype of primary key


    List<Customer>findByGender(Gender gender);


    List<Customer> findByGenderAndAge(Gender gender, int age);
}
