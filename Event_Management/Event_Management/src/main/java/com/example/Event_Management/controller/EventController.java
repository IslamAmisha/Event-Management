package com.example.Event_Management.controller;

import com.example.Event_Management.entity.Events;
import com.example.Event_Management.services.EventServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Events")
public class EventController {

   @Autowired
    private EventServices services;

   @PostMapping("/registration")
   public Events registration(@RequestBody Events events)
   {
       return services.registration(events);
   }

   @GetMapping("/ListOfEvents")
   public List<Events> getAllEvents()
   {
       return services.getAllEvents();
   }

   @GetMapping("/searchEvents/{eventName}")
   public Events searchEvents(@PathVariable(value="eventName") String eventName)
   {
       return services.searchEvents(eventName);
   }

   @DeleteMapping("/deleteEvents/{eventId}")
    public String deleteEvents(@PathVariable(value="eventId") Long eventId)
   {
       return services.deleteEvents(eventId);
   }



}
