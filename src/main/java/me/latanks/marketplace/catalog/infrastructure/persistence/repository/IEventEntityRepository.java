package me.latanks.marketplace.catalog.infrastructure.persistence.repository;

import me.latanks.marketplace.catalog.infrastructure.persistence.entity.Event;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.UUID;

@RepositoryRestResource
public interface IEventEntityRepository extends CrudRepository<Event, UUID> {
}
