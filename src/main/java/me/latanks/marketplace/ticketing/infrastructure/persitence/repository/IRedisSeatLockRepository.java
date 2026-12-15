package me.latanks.marketplace.ticketing.infrastructure.persitence.repository;

import me.latanks.marketplace.ticketing.infrastructure.persitence.entity.SeatLock;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

@RepositoryRestResource(exported = false)
public interface IRedisSeatLockRepository extends CrudRepository<SeatLock, String> {

    Optional<SeatLock> findByCustomerId(String customerId);
}
