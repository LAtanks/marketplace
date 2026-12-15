package me.latanks.marketplace.catalog.infrastructure.persistence.repository;

import me.latanks.marketplace.catalog.domain.*;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Repository
public class MongoEventMetadataRepository implements IEventMetadataRepository {

    private final IEventMetadataEntityRepository eventMetadataEntityRepository;
    public MongoEventMetadataRepository(IEventMetadataEntityRepository eventMetadataEntityRepository) {
        this.eventMetadataEntityRepository = eventMetadataEntityRepository;
    }

    @Override
    public Optional<EventMetadata> findByEventId(EventId eventId) {
        return eventMetadataEntityRepository.findByEventId(eventId.id())
                .map(MongoEventMetadataRepository::mapper);
    }

    public static EventMetadata mapper(me.latanks.marketplace.catalog.infrastructure.persistence.entity.EventMetadata eventMetadata){
        var sectors = eventMetadata.getSectors().stream()
                .map(MongoEventMetadataRepository::mapper)
                .collect(Collectors.toMap(
                        sector -> sector.getId().name(),
                        Function.identity()
                ));

        var seats = eventMetadata.getSeats().stream()
                .map(MongoEventMetadataRepository::mapper)
                .collect(Collectors.groupingBy(
                        seat -> sectors.get(seat.getSectorId().name())
                ));

        return new EventMetadata(
                eventMetadata.getEventDescription(),
                eventMetadata.getTechnicalRequirements(),
                seats
        );
    }

    public static Seat mapper(me.latanks.marketplace.catalog.infrastructure.persistence.entity.EventMetadata.Seat seat){
        return new Seat(new SeatId(seat.getCode()), new SectorId(seat.getSectorName()));
    }

    public static Sector mapper(me.latanks.marketplace.catalog.infrastructure.persistence.entity.EventMetadata.Sector sector){
        return new Sector(new SectorId(sector.getName()), sector.getPrice());
    }
}
