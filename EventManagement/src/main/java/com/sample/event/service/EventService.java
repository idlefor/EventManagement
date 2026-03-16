package com.sample.event.service;

import com.sample.event.exception.NoEventsFoundException;
import com.sample.event.exception.ResourceNotFoundException;
import com.sample.event.model.Event;
import com.sample.event.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EventService {
    private final EventRepository repository;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }

    public Event createEvent(Event event) {
        if (event.getEventDate() != null && !event.getEventDate().isAfter(LocalDate.now())) {
            throw new NoEventsFoundException("Event date must be in the future");
        }
        return repository.save(event);
    }

    public List<Event> getAllEvents() {
        List<Event> events = repository.findAll();
        if (events.isEmpty()) {
            throw new NoEventsFoundException("No events found");
        }
        return events;
    }

    public Event getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
    }

    public Event getByCode(String code) {
        return repository.findByRegistrationCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with code: " + code));
    }

    public List<Event> filterByCategory(String category) {
        List<Event> events = repository.findAllByCategoryOrderByCapacityDesc(category);
        if (events.isEmpty()) {
            throw new NoEventsFoundException("No events found for category: " + category);
        }
        return events;
    }
}