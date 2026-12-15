package me.latanks.marketplace.catalog.domain;

import java.util.Optional;

public interface IEventMetadataRepository {
    Optional<EventMetadata> findByEventId(EventId id);
}
