package com.example.b3startup2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.b3startup2.model.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
}