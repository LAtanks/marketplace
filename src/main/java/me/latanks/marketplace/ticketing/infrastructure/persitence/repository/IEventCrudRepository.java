package me.latanks.marketplace.ticketing.infrastructure.persitence.repository;



import me.latanks.marketplace.ticketing.infrastructure.persitence.entity.Event;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.UUID;

@RepositoryRestResource(exported = false, path = "_event")
public interface IEventCrudRepository extends CrudRepository<Event, UUID> {

    boolean existsByCorrelationIdAndSectors_Seats_CorrelationId(UUID eventId, String seatId);
}
