package com.sample.event.respository;

import com.sample.event.model.Event;
import com.sample.event.repository.EventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class EventRepositoryTest {

    @Autowired
    private EventRepository eventRepository;

    @BeforeEach
    public void setUp() {
        eventRepository.deleteAll();

        // Extended mock data for more comprehensive testing
        eventRepository.save(new Event(null, "Tech Summit", "TECH", 100, LocalDate.now().plusDays(10), "EVT-1001"));
        eventRepository.save(new Event(null, "Code Workshop", "TECH", 50, LocalDate.now().plusDays(15), "EVT-1002"));
        eventRepository.save(new Event(null, "Cloud Expo", "TECH", 300, LocalDate.now().plusDays(5), "EVT-1003"));

        eventRepository.save(new Event(null, "Health Expo", "HEALTH", 200, LocalDate.now().plusDays(20), "EVT-2001"));
        eventRepository.save(new Event(null, "Yoga Retreat", "HEALTH", 20, LocalDate.now().plusDays(30), "EVT-2002"));

        eventRepository.save(new Event(null, "Music Festival", "ENTERTAINMENT", 500, LocalDate.now().plusDays(40), "EVT-3001"));
    }

    @Test
    public void testFindAllByCategoryOrderByCapacityDesc_TechCategory() {
        // ACT
        List<Event> techEvents = eventRepository.findAllByCategoryOrderByCapacityDesc("TECH");

        // ASSERT
        assertThat(techEvents).hasSize(3);
        // Verify sorting: 300 -> 100 -> 50
        assertThat(techEvents.get(0).getCapacity()).isEqualTo(300);
        assertThat(techEvents.get(1).getCapacity()).isEqualTo(100);
        assertThat(techEvents.get(2).getCapacity()).isEqualTo(50);
        assertThat(techEvents.get(0).getName()).isEqualTo("Cloud Expo");
    }

    @Test
    public void testFindAllByCategoryOrderByCapacityDesc_HealthCategory() {
        // ACT
        List<Event> healthEvents = eventRepository.findAllByCategoryOrderByCapacityDesc("HEALTH");

        // ASSERT
        assertThat(healthEvents).hasSize(2);
        // Verify sorting: 200 -> 20
        assertThat(healthEvents.get(0).getCapacity()).isEqualTo(200);
        assertThat(healthEvents.get(1).getCapacity()).isEqualTo(20);
    }

    @Test
    public void testFindByRegistrationCode_Found() {
        // ACT
        Optional<Event> event = eventRepository.findByRegistrationCode("EVT-3001");

        // ASSERT
        assertThat(event).isPresent();
        assertThat(event.get().getName()).isEqualTo("Music Festival");
        assertThat(event.get().getCapacity()).isEqualTo(500);
    }

    @Test
    public void testFindByRegistrationCode_NotFound() {
        // ACT
        Optional<Event> event = eventRepository.findByRegistrationCode("EVT-9999");

        // ASSERT
        assertThat(event).isNotPresent();
    }

    @Test
    public void testFindByName_Found() {
        // ACT
        Optional<Event> event = eventRepository.findByName("Yoga Retreat");

        // ASSERT
        assertThat(event).isPresent();
        assertThat(event.get().getRegistrationCode()).isEqualTo("EVT-2002");
    }

    @Test
    public void testFindByName_CaseSensitiveCheck() {
        // ACT - Standard findByName is usually case-sensitive depending on DB collation
        Optional<Event> event = eventRepository.findByName("yoga retreat");

        // ASSERT
        assertThat(event).isNotPresent();
    }
}