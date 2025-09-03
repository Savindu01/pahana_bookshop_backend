package com.PahanaEdu.pos.entity;

import jakarta.persistence.*;

@Entity
@Table(name="customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customerId;

    @Column (name = "account_number", length =45)
    private String accountNumber;

    @Column(name = "customer_name", length =100 , nullable = false)
    private String customerName;

    @Column(name = "customer_address", length =200)
    private String customerAddress;

   @Column(name = "contact_number", length = 10)
    private int contactNumber;

   @Column(name="customer_email",length = 100)
   private String customerEmail;

    public Customer() {
    }

    public Customer(String accountNumber, String customerName, String customerAddress, int contactNumber, String customerEmail) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.contactNumber = contactNumber;
        this.customerEmail = customerEmail;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public int getContactNumber() {
        return contactNumber;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public void setContactNumber(int contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    @Override
    public String toString() {
        return "Customer{" +
                ", accountNumber='" + accountNumber + '\'' +
                ", customerName='" + customerName + '\'' +
                ", customerAddress='" + customerAddress + '\'' +
                ", contactNumber=" + contactNumber +
                ", customerEmail='" + customerEmail + '\'' +
                '}';
    }
}










