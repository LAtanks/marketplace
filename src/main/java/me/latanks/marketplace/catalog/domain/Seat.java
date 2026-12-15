package me.latanks.marketplace.catalog.domain;


import lombok.Data;

@Data
public class Seat {
    private SeatId id;
    private SectorId sectorId;

    public Seat(SeatId id, SectorId sectorId) {
        this.id = id;
        this.sectorId = sectorId;
    }
}
