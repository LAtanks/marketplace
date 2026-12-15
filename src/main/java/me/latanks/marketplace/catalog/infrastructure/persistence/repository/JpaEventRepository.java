package me.latanks.marketplace.catalog.infrastructure.persistence.repository;

import me.latanks.marketplace.catalog.domain.Event;
import me.latanks.marketplace.catalog.domain.EventId;
import me.latanks.marketplace.catalog.domain.IEventRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Repository
public class JpaEventRepository implements IEventRepository {

    private final IEventEntityRepository eventEntityRepository;

    public JpaEventRepository(IEventEntityRepository eventEntityRepository) {
        this.eventEntityRepository = eventEntityRepository;
    }

    @Override
    public List<Event> findAll() {
        var iterable =  eventEntityRepository.findAll();
        return StreamSupport.stream(iterable.spliterator(), false)
                .map(JpaEventRepository::mapper).toList();
    }

    private static Event mapper(me.latanks.marketplace.catalog.infrastructure.persistence.entity.Event event){
        return new Event(new EventId(event.getId()), event.getTitle(), event.getDate(), Optional.empty());
    }
}
