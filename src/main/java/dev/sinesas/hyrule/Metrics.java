package dev.sinesas.hyrule;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;
import java.util.UUID;

record OrderPlaced(UUID id) {}

@Component
class Metrics {
    private final MeterRegistry meters;
    Metrics(MeterRegistry meters) { this.meters=meters; }
    @TransactionalEventListener
    public void onOrder(OrderPlaced event) {
        meters.counter("market.orders.committed").increment();
    }
}
