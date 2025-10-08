package com.example.Event_Management.services;

import com.example.Event_Management.dto.AttendeeReq;
import com.example.Event_Management.dto.AttendeeResponse;
import com.example.Event_Management.entity.Attendees;
import com.example.Event_Management.entity.Events;

import java.util.List;

public interface AttendeeServices {

    AttendeeResponse registration(String eventName, AttendeeReq a);

    List<AttendeeResponse> getEvents(String email);

    String cancelRegistration(String email,String eventName);
}
