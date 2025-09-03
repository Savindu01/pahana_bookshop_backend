package com.PahanaEdu.pos.controller;

import com.PahanaEdu.pos.dto.CustomerDto;
import com.PahanaEdu.pos.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/customer")
@CrossOrigin
public class CustomerController {

    @Autowired
    private CustomerService Customerservice;


    @PostMapping("/save")
    public String saveCustomer(@RequestBody CustomerDto customerDto) {
        Customerservice.saveCustomer(customerDto);
        return "saved";
    }

    @PutMapping("/update")
    public String updateCustomer(@RequestBody CustomerDto customerDto) {
        Customerservice.updateCustomer(customerDto);
        return "update";
    }

    @GetMapping(
            path = "/get-by-id",
            params="id"
    )
    public CustomerDto getCustomerById(@RequestParam(value = "id") int customerId){
        CustomerDto customerDto=Customerservice.getCustomerById(customerId);
         return customerDto;
    }

    @GetMapping(
            path="/get-all-customers"
    )
   public List<CustomerDto> getAllCustomers(){
        List<CustomerDto> allCustomers = Customerservice.getAllCustomers();
        return allCustomers;
    }

    @DeleteMapping(
            path="delete-customer/{id}"
    )
    public String deleteCustomer(@PathVariable(value = "id") int customerId){
        String deleted = Customerservice.deleteCustomer(customerId);
        return deleted;
    }

}

