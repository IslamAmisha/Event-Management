package com.example.Event_Management.services;

import com.example.Event_Management.dto.AttendeeReq;
import com.example.Event_Management.dto.AttendeeResponse;
import com.example.Event_Management.entity.Attendees;
import com.example.Event_Management.entity.Events;
import com.example.Event_Management.repo.AttendeesRepo;
import com.example.Event_Management.repo.EventsRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendeeServicesImplement implements AttendeeServices{

    @Autowired
    private AttendeesRepo attendeeRepository;

    @Autowired
    private EventsRepo repository;

    @Override
    public AttendeeResponse registration(String eventName, AttendeeReq a) {
        Events event = repository.findByEventName(eventName)
                .orElseThrow(()-> new RuntimeException("Event not found"));


        if (event.getStatus()== Events.EventStatus.COMPLETED || event.getStatus()== Events.EventStatus.CANCELLED)
        {
            throw new RuntimeException("Registration is done for upcoming/ongoing events only....");
        }

        Attendees attendee = new Attendees();
        attendee.setName(a.getName());
        attendee.setEmail(a.getEmail());
        attendee.setPassword(a.getPassword());
        attendee.setEvent(event);

        Attendees save = attendeeRepository.save(attendee);

        AttendeeResponse resp = new AttendeeResponse();
        resp.setName(save.getName());
        resp.setEmail(save.getEmail());
        resp.setEventName(event.getEventName());
        resp.setEventType(event.getEventType());
        resp.setOrganizedBy(event.getOrganizedBy());
        resp.setDate(event.getDate());
        resp.setTime(event.getTime());
        resp.setVenue(event.getVenue());

        return resp;
    }

    @Override
    public List<AttendeeResponse> getEvents(String email) {
        List<Attendees> attendeesList = attendeeRepository.findByEmail(email);

        if (attendeesList.isEmpty()) {
            return List.of();
        }

        return attendeesList.stream()
                .map(attendees -> {
                    Events event = attendees.getEvent();
                    if (event == null)
                        return null;

                    AttendeeResponse resp= new AttendeeResponse();
                    resp.setName(attendees.getName());
                    resp.setEmail(attendees.getEmail());
                    resp.setEventName(event.getEventName());
                    resp.setEventType(event.getEventType());
                    resp.setOrganizedBy(event.getOrganizedBy());
                    resp.setDate(event.getDate());
                    resp.setTime(event.getTime());
                    resp.setVenue(event.getVenue());
                    return resp;
                })
                .filter(resp -> resp!= null)
                .toList();
    }

    @Override
    @Transactional
    public String cancelRegistration(String email, String eventName) {
        List<Attendees> attendeesList = attendeeRepository.findByEmail(email);

        if (attendeesList.isEmpty()) {
            throw new RuntimeException("Attendee not found");
        }

        attendeeRepository.deleteByEmailAndEvent_EventName(email, eventName);

        return "Registration cancelled for event: " + eventName;
    }

}
