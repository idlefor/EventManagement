package com.sample.event.model;

import com.sample.event.validation.FutureDate;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is mandatory")
    private String name;

    @NotBlank(message = "Category is mandatory")
    private String category;

    @Positive(message = "Capacity must be positive")
    private Integer capacity;

    @FutureDate
    private LocalDate eventDate;

    @Pattern(regexp = "^EVT-\\d{4}$", message = "Code must match EVT-XXXX")
    private String registrationCode;

    public Event() {}

    public Event(Long id, String name, String category, Integer capacity, LocalDate eventDate, String registrationCode) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.capacity = capacity;
        this.eventDate = eventDate;
        this.registrationCode = registrationCode;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public LocalDate getEventDate() { return eventDate; }
    public void setEventDate(LocalDate eventDate) { this.eventDate = eventDate; }
    public String getRegistrationCode() { return registrationCode; }
    public void setRegistrationCode(String registrationCode) { this.registrationCode = registrationCode; }
}