package com.example.b3startup2.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.b3startup2.model.Event;
import com.example.b3startup2.model.Registration;
import com.example.b3startup2.model.User;
import com.example.b3startup2.repository.EventRepository;
import com.example.b3startup2.repository.RegistrationRepository;
import com.example.b3startup2.repository.UserRepository;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    public RegistrationService(RegistrationRepository registrationRepository,UserRepository userRepository,EventRepository eventRepository) {
        this.registrationRepository = registrationRepository;
        this.userRepository = userRepository;
        this.eventRepository = eventRepository;
    }

    public String joinEvent(Long userId, Long eventId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (registrationRepository.existsByUserAndEvent(user, event)) {
            return "User already joined this event";
        }

        registrationRepository.save(new Registration(user, event));
        return "Event joined successfully";
    }

    public List<Registration> getUserRegistrations(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return registrationRepository.findByUser(user);
    }
}