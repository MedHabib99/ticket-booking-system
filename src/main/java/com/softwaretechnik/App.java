package com.softwaretechnik;

import com.softwaretechnik.model.Event;
import com.softwaretechnik.service.BookingService;

import java.time.LocalDateTime;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        BookingService service = new BookingService();
        service.eventHinzufuegen(new Event("H1", "Hop-on Hop-off City Tour", LocalDateTime.now().plusDays(1), 20));

        System.out.println("Touren:");
        service.eventsAnzeigen().forEach(System.out::println);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Tickets: ");
        int tickets = Integer.parseInt(scanner.nextLine());

        var buchung = service.buchenErstesEvent(name, tickets);
        System.out.println("Buchung: " + buchung);

        System.out.println("Alle Buchungen:");
        service.buchungenAnzeigen().forEach(System.out::println);

        System.out.println("Ende");
    }
}
