package com.PahanaEdu.pos.service.impl;

import com.PahanaEdu.pos.dto.CustomerDto;
import com.PahanaEdu.pos.entity.Customer;
import com.PahanaEdu.pos.repo.CustomerRepo;
import com.PahanaEdu.pos.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceIMPL implements CustomerService {


  @Autowired
    private CustomerRepo customerRepo;

    @Override
    public List<CustomerDto> getAllCustomers() {

        List<Customer>getAllcourses=customerRepo.findAll();
        List<CustomerDto>customerDtoList=new ArrayList<>();

        for (Customer customer : getAllcourses)
        {
            CustomerDto courseDto=new CustomerDto(
                    customer.getCustomerId(),
                    customer.getAccountNumber(),
                    customer.getCustomerName(),
                    customer.getCustomerAddress(),
                    customer.getContactNumber(),
                    customer.getCustomerEmail()
            );
            customerDtoList.add(courseDto);
        }

        return customerDtoList;
    }

    @Override
    public String saveCustomer( CustomerDto customerDto){
       Customer customer=new Customer(
               customerDto.getAccountNumber(),
               customerDto.getCustomerName(),
               customerDto.getCustomerAddress(),
               customerDto.getContactNumber(),
               customerDto.getCustomerEmail());
       customerRepo.save(customer);
        return "saved";
    }

    @Override
    public String updateCustomer(CustomerDto customerDto) {
          if(customerRepo.existsById(customerDto.getCustomerId())){
              Customer customer=customerRepo.getReferenceById(customerDto.getCustomerId());
              customer.setCustomerName(customerDto.getCustomerName());
              customer.setCustomerAddress(customerDto.getCustomerAddress());
              customer.setCustomerEmail(customerDto.getCustomerEmail());
              customer.setContactNumber(customerDto.getContactNumber());
              customer.setAccountNumber(customerDto.getAccountNumber());

              customerRepo.save(customer);
              return customerDto.getCustomerName() + "Updated Successful";

          }else{
              throw new RuntimeException("no data found for that id");

          }


    }

    @Override
    public CustomerDto getCustomerById(int customerId) {
       if(customerRepo.existsById(customerId)){
           Customer customer=customerRepo.getReferenceById(customerId);
           CustomerDto customerDto=new CustomerDto(
                   customer.getCustomerId(),
                   customer.getAccountNumber(),
                   customer.getCustomerName(),
                   customer.getCustomerAddress(),
                   customer.getContactNumber(),
                   customer.getCustomerEmail()
           );
           return customerDto;
       }else{
           throw new RuntimeException("no customer");
       }
   }

    @Override
    public String deleteCustomer(int customerId) {
        if(customerRepo.existsById(customerId)) {
            customerRepo.deleteById(customerId);
            return "Deleted";

        }else{
            throw new RuntimeException("No customer found");
        }

    }

}



