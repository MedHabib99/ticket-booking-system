package com.softwaretechnik.repo;

import com.softwaretechnik.model.Booking;

import java.util.ArrayList;
import java.util.List;

public class BookingRepo {
    private final List<Booking> buchungen = new ArrayList<>();

    public void speichern(Booking b) { buchungen.add(b); }
    public List<Booking> alle() { return buchungen; }
}
