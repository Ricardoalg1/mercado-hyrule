package dev.sinesas.hyrule;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class MarketTest {
    @Autowired MockMvc mockMvc;
    @Autowired Archive archive;

    @Test void catalog() throws Exception {
        mockMvc.perform(get("/bow")).andExpect(status().isOk()).andExpect(jsonPath("$.price").value(40));
        mockMvc.perform(get("/potion")).andExpect(status().isOk()).andExpect(jsonPath("$.price").value(25));
    }

    @Test void shrine() throws Exception {
        mockMvc.perform(get("/shrines/7")).andExpect(content().string("Shrine 7"));
    }

    @Test void relic() throws Exception {
        mockMvc.perform(get("/relics/7")).andExpect(status().isNotFound());
        archive.save(new Relic(7L, "Compass"));
        mockMvc.perform(get("/relics/7")).andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Compass"));
    }
}
