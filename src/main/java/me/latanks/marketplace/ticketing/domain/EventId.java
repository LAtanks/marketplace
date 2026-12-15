package me.latanks.marketplace.ticketing.domain;


import org.springframework.util.Assert;

import java.util.UUID;

public record EventId(UUID id) {
    public EventId{
        Assert.notNull(id, "Id MUST NOT be null!");
    }

    public EventId (String id) {
        this(UUID.fromString(id));
    }
}
