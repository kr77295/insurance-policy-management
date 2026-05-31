package com.insurance.service;

import com.insurance.model.Customer;
import com.insurance.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public List<Customer> getAllCustomers() { return customerRepository.findAll(); }
    public Customer getCustomerById(Long id) { return customerRepository.findById(id).orElse(null); }
    public Customer getCustomerByEmail(String email) { return customerRepository.findByEmail(email); }
    public Customer createCustomer(Customer customer) { return customerRepository.save(customer); }

    public Customer updateCustomer(Long id, Customer details) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found: " + id));
        if (details.getFirstName() != null) customer.setFirstName(details.getFirstName());
        if (details.getLastName() != null) customer.setLastName(details.getLastName());
        if (details.getEmail() != null) customer.setEmail(details.getEmail());
        if (details.getPhone() != null) customer.setPhone(details.getPhone());
        if (details.getAddress() != null) customer.setAddress(details.getAddress());
        if (details.getCity() != null) customer.setCity(details.getCity());
        if (details.getState() != null) customer.setState(details.getState());
        if (details.getZipCode() != null) customer.setZipCode(details.getZipCode());
        return customerRepository.save(customer);
    }

    public void deleteCustomer(Long id) { customerRepository.deleteById(id); }
}
