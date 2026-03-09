package com.example.b3startup2.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.b3startup2.model.Event;
import com.example.b3startup2.model.Registration;
import com.example.b3startup2.model.User;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    boolean existsByUserAndEvent(User user, Event event);
    List<Registration> findByUser(User user);
}