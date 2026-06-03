package com.java.junit;

import com.java.junit.model.Customer;
import com.java.junit.service.CustomerService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerServiceTest {
    private CustomerService customerService;
    private List<Customer> customers;

    @BeforeEach
    public void setUp(){
        customers = new ArrayList<>(List.of(Customer.builder()
                        .id(100)
                        .name("Kiran")
                        .email("kiran@gmail.com")
                        .balance(200.00)
                .build(),
                Customer.builder()
                        .id(101)
                        .name("krishna")
                        .email("krishna@gmail.com")
                        .balance(400.00)
                        .build()
                ));
        customerService = new CustomerService(customers);
    }

    @Test
    @DisplayName("Should Add Customer Successfully when the data is valid")
    void shouldAddCustomerWhenDataIsValid(){
        Customer customer = new Customer(102 , "kiran" , "kiran@gmail.com" , 500.00);
        Customer result = customerService.save(customer);
        assertEquals("sai" , result.getName(), "customer name should be kiran");

    }

    @AfterEach
    public void tearDown(){
        customerService = null;
        customers = null;
    }
}
