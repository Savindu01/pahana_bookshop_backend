package com.PahanaEdu.pos.dto;



public class CustomerDto {

    private int customerId;
    private String accountNumber;
    private String customerName;
    private String customerAddress;
    private int contactNumber;
    private String customerEmail;


    public CustomerDto() {
    }

    public CustomerDto(int customerId, String accountNumber, String customerName, String customerAddress, int contactNumber, String customerEmail) {
        this.customerId = customerId;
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
        return "CustomerDto{" +
                "customerId=" + customerId +
                ", accountNumber='" + accountNumber + '\'' +
                ", customerName='" + customerName + '\'' +
                ", customerAddress='" + customerAddress + '\'' +
                ", contactNumber=" + contactNumber +
                ", customerEmail='" + customerEmail + '\'' +
                '}';
    }
}
