package me.latanks.marketplace.registration.domain;

import java.util.List;

public interface ICustomerRepository {
    Customer save(Customer customer);
    List<Customer> findAll();
}
