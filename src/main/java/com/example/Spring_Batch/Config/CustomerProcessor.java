package com.example.Spring_Batch.Config;

import com.example.Spring_Batch.Entity.Customer;
import org.springframework.batch.item.ItemProcessor;

public class CustomerProcessor implements ItemProcessor<Customer, Customer> {


    @Override
    public Customer process(Customer customer) throws Exception {
        if (customer.getFirstName() == null || customer.getLastName() == null ||
            customer.getEmail() == null || customer.getGender() == null || customer.getContactNo() == null ||
            customer.getCountry() == null || customer.getDob() == null) {
            System.out.println("Invalid customer record: " + customer + ". Reason: One or more fields are null. Skipping save.");
            return null; 
        }
        return customer;
    }
}
