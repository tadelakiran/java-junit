package com.java.junit.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class Customer {
    private int id;
    private String name;
    private String email;
    private double balance;
}
