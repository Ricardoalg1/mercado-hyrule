package dev.sinesas.hyrule;

import java.util.UUID;
import java.net.URI;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import java.security.Principal;

@Entity
@Table(name="market_orders")
class MarketOrder {
    @Id UUID id;
    @Version Long version;
    @Column(nullable=false) String buyer;
    String item;
    int units;
    int total;
    protected MarketOrder() {}
    MarketOrder(UUID id, String buyer, Quote q) {
        this.id=id;
        this.buyer=buyer;
        this.item=q.item();
        this.units=q.units();
        this.total=q.total();
    }
    Receipt receipt() { return new Receipt(id,item,units,total); }
}
record Receipt(UUID id, String item, int units, int total) {}
interface Orders extends JpaRepository<MarketOrder,UUID> {
    Slice<MarketOrder> findByBuyerOrderByIdAsc(String buyer, Pageable page);
}
record Placement(Receipt receipt, boolean created) {}

@Service
class Checkout {
    private final Orders orders;
    private final Pricing pricing;
    private final org.springframework.context.ApplicationEventPublisher events;
    Checkout(Orders orders, Pricing pricing, org.springframework.context.ApplicationEventPublisher events) {
        this.events=events;
        this.orders=orders;
        this.pricing=pricing;
    }
    @Transactional
    public Placement place(String buyer, UUID id, Cart cart) {
        var existing=orders.findById(id);
        if(existing.isPresent()){
            MarketOrder old=existing.get();
            if(!old.buyer.equals(buyer) || !old.item.equals(cart.item()) || old.units!=cart.units())
                throw new ResponseStatusException(HttpStatus.CONFLICT);
            return new Placement(old.receipt(),false);
        }
        Quote quote=pricing.quote(cart.bundle());
        MarketOrder saved=orders.saveAndFlush(new MarketOrder(id,buyer,quote));
        events.publishEvent(new OrderPlaced(saved.id));
        return new Placement(saved.receipt(),true);
    }
}
@RestController
@RequestMapping("/api/orders")
class OrderApi {
    private final Orders orders;
    private final Checkout checkout;
    OrderApi(Orders orders, Checkout checkout) {
        this.orders=orders;
        this.checkout=checkout;
    }
    @PostMapping
    ResponseEntity<Receipt> place(Principal user, @RequestHeader("Idempotency-Key") UUID id,
                                   @RequestBody @Valid Cart cart) {
        var result=checkout.place(user.getName(),id,cart);
        return result.created()
            ? ResponseEntity.created(URI.create("/api/orders/"+id)).body(result.receipt())
            : ResponseEntity.ok(result.receipt());
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    ProblemDetail conflict() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,"Order conflict");
    }
    @GetMapping("/{id}")
    ResponseEntity<Receipt> find(Principal user, @PathVariable UUID id) {
        return ResponseEntity.of(orders.findById(id).filter(x -> x.buyer.equals(user.getName()))
            .map(MarketOrder::receipt));
    }
    @GetMapping
    java.util.List<Receipt> list(Principal user, @RequestParam(defaultValue="0") int page) {
        if(page<0 || page>10000) throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        return orders.findByBuyerOrderByIdAsc(user.getName(),PageRequest.of(page,10))
                     .map(MarketOrder::receipt).getContent();
    }
}
