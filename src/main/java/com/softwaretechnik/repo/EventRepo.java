package com.softwaretechnik.repo;

import com.softwaretechnik.model.Event;

import java.util.ArrayList;
import java.util.List;

public class EventRepo {
    private final List<Event> events = new ArrayList<>();

    public void speichern(Event e) { events.add(e); }
    public List<Event> alle() { return events; }
}
