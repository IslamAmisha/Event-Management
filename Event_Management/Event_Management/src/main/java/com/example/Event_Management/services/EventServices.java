package com.example.Event_Management.services;

import com.example.Event_Management.entity.Events;

import java.util.List;

public interface EventServices {

    Events registration(Events e);

    List<Events> getAllEvents();

    Events searchEvents(String eventName);

    String deleteEvents(Long eventId);

}
