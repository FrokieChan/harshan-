package com.example.b3startup2.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.b3startup2.dto.EventRequest;
import com.example.b3startup2.model.Event;
import com.example.b3startup2.repository.EventRepository;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public Event createEvent(EventRequest request) {
        Event event = new Event(
                request.getTitle(),
                request.getDescription(),
                request.getLocation(),
                request.getDate(),
                request.getStartTime(),
                request.getFinishTime()
        );
        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }
}