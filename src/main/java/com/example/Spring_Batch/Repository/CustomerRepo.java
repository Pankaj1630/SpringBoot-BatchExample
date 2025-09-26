package com.example.Spring_Batch.Repository;

import com.example.Spring_Batch.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepo extends JpaRepository<Customer,Integer> {

}
