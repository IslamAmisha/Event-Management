package com.example.Event_Management.controller;

import com.example.Event_Management.dto.AttendeeReq;
import com.example.Event_Management.dto.AttendeeResponse;
import com.example.Event_Management.services.AttendeeServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Attendee")
public class AttendeeController {

   @Autowired
    private AttendeeServices services;

   @PostMapping("/register/{eventName}")
   public AttendeeResponse registration(@PathVariable String eventName, @RequestBody AttendeeReq a)
   {
       return services.registration(eventName, a);
   }
    @GetMapping("/{email}/events")
    public List<AttendeeResponse> getAttendeeEvents(@PathVariable String email) {
        return services.getEvents(email);
    }

    @DeleteMapping("/{email}/cancel/{eventName}")
    public String cancelRegistration(@PathVariable String email, @PathVariable String eventName) {
        return services.cancelRegistration(email, eventName);
    }

}
