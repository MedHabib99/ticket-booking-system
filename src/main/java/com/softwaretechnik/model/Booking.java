package com.softwaretechnik.model;

import java.util.UUID;

public class Booking {
    private final String id;
    private final String eventId;
    private final String kunde;
    private final int tickets;

    public Booking(String eventId, String kunde, int tickets) {
        this.id = UUID.randomUUID().toString();
        this.eventId = eventId;
        this.kunde = kunde;
        this.tickets = tickets;
    }

    public String getId() { return id; }
    public String getEventId() { return eventId; }
    public String getKunde() { return kunde; }
    public int getTickets() { return tickets; }

    public String toString() {
        return "Buchung " + id + " für Tour " + eventId + " von " + kunde + " (" + tickets + " Tickets)";
    }
}
