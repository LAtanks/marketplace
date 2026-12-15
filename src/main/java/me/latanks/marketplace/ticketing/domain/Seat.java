package me.latanks.marketplace.ticketing.domain;

import lombok.Getter;

import java.util.UUID;

@Getter
public class Seat {

    private UUID  id;
    private SeatId correlationId;

    public Seat(String id) {
        this.id = UUID.randomUUID();
        this.correlationId = new SeatId(id.toString());
    }
}
