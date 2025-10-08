package com.example.Event_Management.repo;

import com.example.Event_Management.entity.Events;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EventsRepo extends JpaRepository<Events,Long> {

    Optional<Events> findByEventName(String eventName);
}
