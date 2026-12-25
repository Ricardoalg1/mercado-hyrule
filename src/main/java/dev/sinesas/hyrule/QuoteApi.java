package dev.sinesas.hyrule;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.context.annotation.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

record Cart(@NotBlank @Size(max=40) String item, @Min(1) @Max(10) int units) {
    Bundle bundle() { return new Bundle(item, units); }
}
@Configuration
class MarketConfiguration {
    @Bean Catalog catalog(Prices prices) {
        return name -> switch(name) {
            case "potion" -> prices.potion();
            case "bow" -> 40;
            default -> throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Unknown item");
        };
    }
    @Bean Pricing pricing(Catalog catalog) { return new Pricing(catalog, n -> n); }
}
@RestController
@RequestMapping("/api/quotes")
class QuoteApi {
    private final Pricing pricing;
    QuoteApi(Pricing pricing) { this.pricing = pricing; }

    @PostMapping
    Quote quote(@Valid @RequestBody Cart cart) { return pricing.quote(cart.bundle()); }
}
