package dev.sinesas.hyrule;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
public class HyruleApp {
    public static void main(String[] args) {
        SpringApplication.run(HyruleApp.class, args);
    }
}

record Item(String name, int price) {}

@Entity
class Relic {
    @Id private Long id;
    private String name;
    protected Relic() {}
    Relic(Long id, String name) { this.id = id; this.name = name; }
    public Long getId() { return id; }
    public String getName() { return name; }
}

interface Archive extends JpaRepository<Relic, Long> {}

@Service
class Prices {
    int potion() { return 25; }
}

@RestController
class Market {
    private final Prices prices;
    private final Archive archive;

    Market(Prices prices, Archive archive) {
        this.prices = prices;
        this.archive = archive;
    }

    @GetMapping("/bow")
    Item bow() { return new Item("Bow", 40); }

    @GetMapping("/potion")
    Item potion() { return new Item("Potion", prices.potion()); }

    @GetMapping("/shrines/{id}")
    String shrine(@PathVariable("id") int id) { return "Shrine " + id; }

    @GetMapping("/relics/{id}")
    ResponseEntity<Relic> find(@PathVariable("id") Long id) {
        return ResponseEntity.of(archive.findById(id));
    }
}
