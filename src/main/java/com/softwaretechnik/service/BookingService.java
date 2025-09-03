package com.softwaretechnik.service;

import com.softwaretechnik.model.Booking;
import com.softwaretechnik.model.Event;
import com.softwaretechnik.repo.BookingRepo;
import com.softwaretechnik.repo.EventRepo;

import java.util.List;

public class BookingService {
    private final EventRepo eventRepo = new EventRepo();
    private final BookingRepo bookingRepo = new BookingRepo();

    public void eventHinzufuegen(Event e) { eventRepo.speichern(e); }
    public List<Event> eventsAnzeigen() { return eventRepo.alle(); }
    public List<Booking> buchungenAnzeigen() { return bookingRepo.alle(); }

    public Booking buchenErstesEvent(String kunde, int tickets) {
        Event e = eventRepo.alle().get(0);
        e.reservieren(tickets);
        Booking b = new Booking(e.getId(), kunde, tickets);
        bookingRepo.speichern(b);
        return b;
    }
}
