package me.latanks.marketplace.registration.domain;

import lombok.Data;
import org.springframework.util.Assert;

@Data
public class Customer {

    private final CustomerId id;
    private final String name;
    private final String email;

    public Customer(CustomerId id, String name, String email) {
        Assert.notNull(name, "Customer name must not be empty");
        Assert.notNull(email, "Customer email must not be empty");

        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Customer (String name, String email) {
        this(new CustomerId(), name, email);
    }
}
