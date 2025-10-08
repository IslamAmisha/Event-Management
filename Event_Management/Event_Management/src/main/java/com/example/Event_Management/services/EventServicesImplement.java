package com.example.Event_Management.services;

import com.example.Event_Management.entity.Events;
import com.example.Event_Management.repo.EventsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventServicesImplement implements EventServices {

    @Autowired
    private EventsRepo repository;

    @Override
    public Events registration(Events e) {
        return repository.save(e);
    }

    @Override
    public List<Events> getAllEvents() {
        return repository.findAll();
    }

    @Override
    public Events searchEvents(String eventName) {

        return repository.findByEventName(eventName).orElseThrow(()->new RuntimeException("Event not found..."));
    }

    @Override
    public String deleteEvents(Long eventId) {

        if (repository.existsById(eventId)) {
            repository.deleteById(eventId);
            return "Event deleted...";
        } else {
            return "Event Not Found";
        }
    }
}
