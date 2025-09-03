package com.PahanaEdu.pos.service;

import com.PahanaEdu.pos.dto.CustomerDto;

import java.util.List;

public interface CustomerService {

    List<CustomerDto> getAllCustomers() ;

    public String saveCustomer(CustomerDto customerDto);

    public String  updateCustomer(CustomerDto customerDto);

    CustomerDto getCustomerById(int customerId);

    String deleteCustomer(int customerId);
}
