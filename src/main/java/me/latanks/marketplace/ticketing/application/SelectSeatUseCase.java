package me.latanks.marketplace.ticketing.application;

import me.latanks.marketplace.ticketing.domain.*;
import me.latanks.marketplace.ticketing.infrastructure.persitence.repository.WorkOfUnitEventRepository;
import org.springframework.stereotype.Service;

@Service
public class SelectSeatUseCase {

    private final IEventRepository eventRepository;


    public SelectSeatUseCase(IEventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public void execute(EventId eventId, SeatId seatId, CustomerId customerId){
        if(!eventRepository.existsSeat(eventId, seatId)){
            throw new SeatNotFoundException(eventId, seatId);
        }

        boolean lock = eventRepository.tryLockSeat(eventId, seatId, customerId);

        if(!lock){
            throw new SeatAlreadyReservedException();
        }


    }
}
