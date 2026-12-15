package me.latanks.marketplace.ticketing.domain;

public class SeatNotFoundException extends RuntimeException {
    public SeatNotFoundException(EventId eventId, SeatId seatId) {
        super(String.format("Seat with id %s not found", seatId));
    }
}
