package me.latanks.marketplace.ticketing.infrastructure.persitence.repository;

import me.latanks.marketplace.ticketing.domain.Customer;
import me.latanks.marketplace.ticketing.domain.ICustomerRepository;
import org.springframework.stereotype.Repository;

@Repository
public class PostgresCustomerRepository implements ICustomerRepository {

    private final ICustomerCrudRepository customerCrudRepository;

    public PostgresCustomerRepository(ICustomerCrudRepository customerCrudRepository) {
        this.customerCrudRepository = customerCrudRepository;
    }

    @Override
    public void save(Customer customer) {
        var entity = new me.latanks.marketplace.ticketing.infrastructure.persitence.entity.Customer(
                customer.getId(),
                customer.getCorrelationId().id(),
                customer.getName()
        );

        customerCrudRepository.save(entity);
    }
}
