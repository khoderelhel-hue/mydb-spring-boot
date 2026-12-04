package com.ktu.mydb.service;
import com.ktu.mydb.entity.Customer;
import com.ktu.mydb.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }
    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }
    public Optional<Customer> getCustomerById(Integer Id){
        return customerRepository.findById(Id);
    }

    public Customer saveCustomer(Customer customer){
        if (customer.getEmail() == null || customer.getEmail().isBlank()){
            throw new IllegalArgumentException("Musteri epostasi bos olamaz.");
        }
        return customerRepository.save(customer);
    }
}
