package com.softwaretechnik.model;

import java.time.LocalDateTime;

public class Event {
    private final String id;
    private final String name;
    private final LocalDateTime datum;
    private final int gesamtPlaetze;
    private int freiePlaetze;

    public Event(String id, String name, LocalDateTime datum, int gesamtPlaetze) {
        this.id = id;
        this.name = name;
        this.datum = datum;
        this.gesamtPlaetze = gesamtPlaetze;
        this.freiePlaetze = gesamtPlaetze;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public LocalDateTime getDatum() { return datum; }
    public int getGesamtPlaetze() { return gesamtPlaetze; }
    public int getFreiePlaetze() { return freiePlaetze; }

    public void reservieren(int plaetze) {
        freiePlaetze = freiePlaetze - plaetze;
    }

    public String toString() {
        return "Tour " + id + " - " + name + " - frei " + freiePlaetze + "/" + gesamtPlaetze + " am " + datum;
    }
}
