package me.latanks.marketplace.ticketing.infrastructure.event;

import me.latanks.marketplace.common.infrastructure.event.dto.CustomerCreated;
import me.latanks.marketplace.common.infrastructure.event.dto.EventUpdated;
import me.latanks.marketplace.ticketing.application.CreateCustomerUseCase;
import me.latanks.marketplace.ticketing.application.CreateEventUserCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class TicketingEventListener {

    private static final Logger logger = LoggerFactory.getLogger(TicketingEventListener.class);

    private final CreateCustomerUseCase createCustomerUseCase;
    private final CreateEventUserCase createEventUserCase;

    public TicketingEventListener(CreateCustomerUseCase createCustomerUseCase, CreateEventUserCase createEventUserCase) {
        this.createCustomerUseCase = createCustomerUseCase;
        this.createEventUserCase = createEventUserCase;
    }

    @EventListener
    @Async
    public void handler(CustomerCreated event){
        logger.info("CustomerCreated received {}", event);
        createCustomerUseCase.execute(event);
    }


    @EventListener
    @Async
    public void handle(EventUpdated event){
        logger.info("EventUpdated received {}", event);
        createEventUserCase.execute(event);
    }

}
