package com.example.Event_Management.repo;

import com.example.Event_Management.dto.AttendeeResponse;
import com.example.Event_Management.entity.Attendees;
import com.example.Event_Management.entity.Events;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AttendeesRepo extends JpaRepository<Attendees,Long> {

    List<Attendees> findByEmail(String email);

    void deleteByEmailAndEvent_EventName(String email, String eventName);
}
