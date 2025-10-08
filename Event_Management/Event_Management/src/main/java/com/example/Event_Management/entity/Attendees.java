package com.example.Event_Management.entity;

import jakarta.persistence.*;

@Entity
public class Attendees {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long attendeeId;
    private String name;
    private String email;
    private String password;

    @ManyToOne(fetch= FetchType.EAGER,optional = false)
    @JoinColumn(name="eventId" ,referencedColumnName = "eventId",nullable=false)
    private Events event;

    public Attendees() {
    }

    public Attendees(Long attendeeId, String name, String email, String password, Events event) {
        this.attendeeId = attendeeId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.event = event;
    }

    public Attendees(String name, String email, String password, Events event) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.event = event;
    }

    public Long getAttendeeId() {
        return attendeeId;
    }

    public void setAttendeeId(Long attendeeId) {
        this.attendeeId = attendeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Events getEvent() {
        return event;
    }

    public void setEvent(Events event) {
        this.event = event;
    }
}
