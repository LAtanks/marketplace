package me.latanks.marketplace.catalog.application;

import me.latanks.marketplace.catalog.application.dto.EventOutput;
import me.latanks.marketplace.catalog.domain.Event;
import me.latanks.marketplace.catalog.domain.IEventMetadataRepository;
import me.latanks.marketplace.catalog.domain.IEventRepository;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class BrowserShowcaseUseCase {
    private static final Logger logger = LoggerFactory.getLogger(BrowserShowcaseUseCase.class);

    private final IEventRepository eventRepository;
    private final IEventMetadataRepository eventMetadataRepository;
    private final EventEnricher eventEnricher;

    public BrowserShowcaseUseCase(IEventRepository eventRepository, IEventMetadataRepository eventMetadataRepository, EventEnricher eventEnricher) {
        this.eventRepository = eventRepository;
        this.eventMetadataRepository = eventMetadataRepository;
        this.eventEnricher = eventEnricher;
    }

    @Cacheable(value = "showcase", unless = "#result.isEmpty()")
    public List<EventOutput> execute(){
        var futures =  eventRepository.findAll().stream().map(eventEnricher::enrich).toList();

        var events = futures.stream()
                .map(CompletableFuture::join)
                .map(EventOutput::from)
                .toList();

        logger.info("{} events enriched", events.size());

        return events;
    }


}
