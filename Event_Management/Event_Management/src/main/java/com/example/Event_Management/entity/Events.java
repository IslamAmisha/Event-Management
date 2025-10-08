package com.example.Event_Management.entity;

import jakarta.persistence.*;

@Entity
public class Events {

    public enum EventStatus {
        UPCOMING, ONGOING, COMPLETED, CANCELLED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long eventId;
    private String eventName;
    private String eventType;
    private String organizedBy;
    private String date;
    private String time;
    private String venue;


    @Enumerated(EnumType.STRING)
    private EventStatus status;

    public Events() {
    }

    public Events(String eventName, String eventType, String organizedBy, String date, String time, String venue, EventStatus status) {
        this.eventName = eventName;
        this.eventType = eventType;
        this.organizedBy = organizedBy;
        this.date = date;
        this.time = time;
        this.venue = venue;
        this.status = status;
    }

    public Events(Long eventId, String eventName, String eventType, String organizedBy, String date, String time, String venue, EventStatus status) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.eventType = eventType;
        this.organizedBy = organizedBy;
        this.date = date;
        this.time = time;
        this.venue = venue;
        this.status = status;
    }

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getOrganizedBy() {
        return organizedBy;
    }

    public void setOrganizedBy(String organizedBy) {
        this.organizedBy = organizedBy;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public EventStatus getStatus() {
        return status;
    }

    public void setStatus(EventStatus status) {
        this.status = status;
    }
}
