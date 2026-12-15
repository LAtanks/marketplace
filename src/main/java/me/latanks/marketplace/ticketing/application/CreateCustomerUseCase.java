package me.latanks.marketplace.ticketing.application;

import me.latanks.marketplace.common.infrastructure.event.dto.CustomerCreated;
import me.latanks.marketplace.ticketing.domain.Customer;
import me.latanks.marketplace.ticketing.domain.ICustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateCustomerUseCase {

    private final ICustomerRepository customerRepository;

    public CreateCustomerUseCase(ICustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void execute(CustomerCreated event) {
        var customer = new Customer(event.id(), event.name());
        customerRepository.save(customer);
    }
}
