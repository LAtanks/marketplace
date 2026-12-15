package me.latanks.marketplace.ticketing.infrastructure.persitence.repository;

import me.latanks.marketplace.ticketing.infrastructure.persitence.entity.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.UUID;

@RepositoryRestResource(exported = false, path = "_customer")
public interface ICustomerCrudRepository extends CrudRepository<Customer, UUID> {
}
