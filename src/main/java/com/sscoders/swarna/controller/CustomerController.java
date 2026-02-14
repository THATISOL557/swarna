package com.sscoders.swarna.controller;

import com.sscoders.swarna.model.Customer;
import com.sscoders.swarna.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<Customer> saveCustomer(@Valid @RequestBody Customer customer){
        Customer addedCustomer = customerService.saveCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(addedCustomer);

    }

    @GetMapping("/all")
    public ResponseEntity<List<Customer>>  getCustomers (){
        List<Customer> allCustomers = customerService.getAllCustomers();
        return ResponseEntity.ok().body(allCustomers);
    }

}
