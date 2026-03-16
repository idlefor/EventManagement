package com.sample.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sample.event.model.Event;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = EventApplication.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@AutoConfigureMockMvc
public class EventApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Create Event - Success")
    public void createEventSuccess() throws Exception {
        Event event = new Event(null, "Charity Run", "COMMUNITY", 100,
                LocalDate.now().plusDays(10), "EVT-1234");

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(event)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Charity Run"));
    }

    @Test
    @DisplayName("Create Event - Validation Failure (Past Date)")
    public void createEventValidationFail() throws Exception {
        Event event = new Event(null, "Past Event", "HEALTH", 50,
                LocalDate.now().minusDays(1), "EVT-9999");

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(event)))
                .andDo(print())
                .andExpect(status().isBadRequest());
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Filter Events - Success and Order Check")
    public void filterEventsSuccess() throws Exception {
        Event e1 = new Event(null, "Event A", "TECH", 50, LocalDate.now().plusDays(5), "EVT-0001");
        Event e2 = new Event(null, "Event B", "TECH", 200, LocalDate.now().plusDays(5), "EVT-0002");

        mockMvc.perform(post("/api/events").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(e1)));
        mockMvc.perform(post("/api/events").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(e2)));

        mockMvc.perform(get("/api/events/filter").param("category", "TECH"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].capacity").value(200))
                .andExpect(jsonPath("$[1].capacity").value(50));
    }
}