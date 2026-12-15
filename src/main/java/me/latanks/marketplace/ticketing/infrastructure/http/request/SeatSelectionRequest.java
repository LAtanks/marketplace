package me.latanks.marketplace.ticketing.infrastructure.http.request;

import me.latanks.marketplace.ticketing.domain.SeatId;

public record SeatSelectionRequest(String id) {

    public SeatId toInput(){
        return new SeatId(id);
    }
}
