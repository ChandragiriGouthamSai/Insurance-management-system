package com.insurance.insurancemanagementsystem.controller;

import com.insurance.insurancemanagementsystem.entity.Customer;
import com.insurance.insurancemanagementsystem.repository.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
  private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer createCustomer(@Valid @RequestBody Customer customer){
        return customerRepository.save(customer);

    }

    @GetMapping
    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    @GetMapping("/{id}")
    public  Customer getCustomerById(@PathVariable Long id){
        return customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id,@Valid @RequestBody Customer customer){
          Customer existingCustomer=customerRepository.findById(id).orElseThrow(()-> new RuntimeException("Customer already exists"));
            existingCustomer.setFullName(customer.getFullName());
            existingCustomer.setEmail(customer.getEmail());
            existingCustomer.setPhone(customer.getPhone());
            existingCustomer.setAddress(customer.getAddress());
        return customerRepository.save(existingCustomer);
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Long id){
        if (id == null){
            throw new IllegalArgumentException("Id is not available");
        }
        Customer customer=customerRepository.findById(id).orElseThrow(()-> new RuntimeException("customer is deleted"));
        customerRepository.delete(customer);

    }


}
