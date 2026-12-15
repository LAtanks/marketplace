package me.latanks.marketplace.ticketing.application;

import me.latanks.marketplace.common.infrastructure.event.dto.EventUpdated;
import me.latanks.marketplace.ticketing.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CreateEventUserCase {

    private final IEventRepository eventRepository;

    public CreateEventUserCase(IEventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public void execute(EventUpdated event) {
        Map<Sector, List<Seat>> seats = event.sectors().stream()
                .collect(Collectors.toMap(
                        sector -> new Sector(sector.id(), sector.price()),
                                sector -> sector.seats().stream()
                                        .map(seatDto -> new Seat(seatDto.number()))
                                        .toList()
                ));

        eventRepository.save(new Event(event.id(), seats));
    }
}
