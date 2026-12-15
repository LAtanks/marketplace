package me.latanks.marketplace.catalog.infrastructure.http;

import me.latanks.marketplace.catalog.application.BrowserShowcaseUseCase;
import me.latanks.marketplace.catalog.application.dto.EventOutput;
import me.latanks.marketplace.catalog.domain.Event;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/showcase")
public class ShowcaseController {

    private final BrowserShowcaseUseCase browserShowcaseUseCase;

    public ShowcaseController(BrowserShowcaseUseCase browserShowcaseUseCase) {
        this.browserShowcaseUseCase = browserShowcaseUseCase;
    }

    @GetMapping
    List<EventOutput> browserShowcase() {
        return browserShowcaseUseCase.execute();
    }
}
