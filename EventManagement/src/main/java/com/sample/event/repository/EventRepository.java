package com.sample.event.repository;

import com.sample.event.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findAllByCategoryOrderByCapacityDesc(String category);
    Optional<Event> findByRegistrationCode(String registrationCode);
    Optional<Event> findByName(String name);
}