package com.java.junit.service;

import com.java.junit.exception.CustomerExistsException;
import com.java.junit.exception.CustomerNotFoundException;
import com.java.junit.model.Customer;

import java.util.List;

public class CustomerService {
    private List<Customer> customers;

    public CustomerService(List<Customer> customer) {
        this.customers = customer;
    }

    public Customer save(Customer customer) {
        customers.stream().filter(c -> c.getId() == customer.getId()).findFirst().ifPresent(c -> {
            throw new CustomerExistsException("Customer Already Exists" + c.getId());
        });
        customers.add(customer);
        return customer;
    }

    public List<Customer> getAllCustomers(){
        return customers;
    }
    public Customer getCustomerById(int id){
      return  customers.stream()
                .filter(c->c.getId() == id)
                .findFirst()
                .orElseThrow(()->
                 new CustomerNotFoundException("Customer Not Found with the ID : " + id));
    }
    public boolean deleteCustomer(int id){
        boolean removed = customers.removeIf(c->c.getId() == id);
        if (!removed) {
            throw new CustomerNotFoundException("Customer not deleted, With the ID : " + id);
        }
        return true;
    }
    public double getTotalbalance(){
        return customers.stream().mapToDouble(Customer::getBalance).sum();
    }
}
