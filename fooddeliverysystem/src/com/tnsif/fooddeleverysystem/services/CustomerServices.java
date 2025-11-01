package com.tnsif.fooddeleverysystem.services;
import com.tnsif.fooddeleverysystem.entities.*;

import java.util.*;

public class CustomerServices {
	private List<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer c) { customers.add(c); }
    public Customer findCustomerById(int id) {
        return customers.stream().filter(c -> c.getUserId() == id).findFirst().orElse(null);
    }
    public List<Customer> getCustomers() { return customers; }

}
