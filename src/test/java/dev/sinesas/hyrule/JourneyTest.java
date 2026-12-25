package dev.sinesas.hyrule;

import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.*;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import io.micrometer.core.instrument.MeterRegistry;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMockMvc
class JourneyTest {
    @Autowired MockMvc mvc;
    @Autowired MeterRegistry metrics;
    @Autowired Orders orders;
    MockHttpServletRequestBuilder order(UUID key, int units) {
        return post("/api/orders").with(user("link")).with(csrf())
            .header("Idempotency-Key",key).contentType("application/json")
            .content("{\"item\":\"bow\",\"units\":"+units+"}");
    }
    @Test void quote() throws Exception {
        mvc.perform(post("/api/quotes").with(user("link")).with(csrf())
           .contentType("application/json").content("{\"item\":\"potion\",\"units\":3}"))
           .andExpect(status().isOk()).andExpect(jsonPath("$.total").value(75));
    }
    @Test void invalid() throws Exception {
        mvc.perform(order(UUID.randomUUID(),0)).andExpect(status().isBadRequest());
        mvc.perform(order(UUID.randomUUID(),11)).andExpect(status().isBadRequest());
        mvc.perform(post("/api/quotes").with(user("link")).with(csrf()).contentType("application/json")
          .content("{\"item\":\"unknown\",\"units\":1}")).andExpect(status().isNotFound());
    }
    @Test void retry() throws Exception {
        UUID id=UUID.randomUUID();
        double before=metrics.counter("market.orders.committed").count();
        mvc.perform(order(id,2)).andExpect(status().isCreated())
            .andExpect(header().string("Location","/api/orders/"+id))
            .andExpect(jsonPath("$.total").value(80));
        mvc.perform(order(id,2)).andExpect(status().isOk());
        mvc.perform(order(id,3)).andExpect(status().isConflict());
        assertEquals(before+1,metrics.counter("market.orders.committed").count());
        assertEquals(2,orders.findById(id).orElseThrow().units);
    }
    @Test void ownership() throws Exception {
        UUID id=UUID.randomUUID();
        mvc.perform(order(id,1)).andExpect(status().isCreated());
        mvc.perform(get("/api/orders/"+id).with(user("zelda"))).andExpect(status().isNotFound());
        mvc.perform(get("/api/orders/"+id).with(user("link"))).andExpect(status().isOk())
           .andExpect(jsonPath("$.buyer").doesNotExist());
    }
    @Test void pages() throws Exception {
        mvc.perform(get("/api/orders?page=-1").with(user("link"))).andExpect(status().isBadRequest());
        mvc.perform(get("/api/orders").with(user("new"))).andExpect(content().json("[]"));
    }
    @Test void access() throws Exception {
        mvc.perform(get("/api/orders")).andExpect(status().isUnauthorized());
        mvc.perform(post("/api/orders").with(user("link"))).andExpect(status().isForbidden());
        mvc.perform(get("/csrf").with(user("link"))).andExpect(jsonPath("$.token").isNotEmpty());
    }
    @Test void health() throws Exception {
        mvc.perform(get("/actuator/health")).andExpect(status().isOk());
        mvc.perform(get("/actuator/metrics").with(user("link"))).andExpect(status().isForbidden());
        mvc.perform(get("/actuator/metrics").with(user("admin").roles("ADMIN"))).andExpect(status().isOk());
    }
}
