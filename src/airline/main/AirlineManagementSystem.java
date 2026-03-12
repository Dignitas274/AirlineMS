package airline.main;
import airline.enums.*;
import airline.model.*;
import airline.model.notification.*;
import airline.model.payment.*;
import airline.service.*;

import java.util.*;

public class AirlineManagementSystem {
    public static void main(String[] args) {
        System.out.println("AIRLINE MANAGEMENT SYSTEM  — CS210 Lab 7\n");

        System.out.println("--- [1] Airline Infrastructure ---");

        Airline airline = new Airline("SkyWave Airlines", "SW");

        Address jfkAddr = new Address("Jamaica, Queens", "New York", "NY", "11430", "USA");
        Address lhrAddr = new Address("Longford", "London", "England", "TW6 1AP", "UK");
        Address nrtAddr = new Address("Furugome", "Narita", "Chiba", "282-0004", "Japan");
        Airport jfk = new Airport("John F. Kennedy International", jfkAddr, "JFK");
        Airport lhr = new Airport("London Heathrow", lhrAddr, "LHR");
        Airport nrt = new Airport("Narita International", nrtAddr, "NRT");

        Aircraft boeing777 = new Aircraft("SkyWave One", "Boeing 777", 2019);
        boeing777.addSeat(new Seat("1A", SeatType.REGULAR, SeatClass.FIRST_CLASS));
        boeing777.addSeat(new Seat("10A", SeatType.REGULAR, SeatClass.BUSINESS));
        boeing777.addSeat(new Seat("25A", SeatType.EXTRA_LEG_ROOM, SeatClass.ECONOMY_PLUS));
        boeing777.addSeat(new Seat("35B", SeatType.REGULAR, SeatClass.ECONOMY));
        boeing777.addSeat(new Seat("35C", SeatType.ACCESSIBLE, SeatClass.ECONOMY));

        System.out.println("  Airline : " + airline);
        System.out.println("  Aircraft: " + boeing777);
        System.out.println("  Airports: " + jfk + ", " + lhr + ", " + nrt);

        System.out.println("\n--- [2] Admin Operations ---");

        Account adminAccount = new Account("admin01", "securePass");
        Admin admin = new Admin("Alice Johnson", jfkAddr, "alice@skywave.com",
                "+1-555-0100", adminAccount);
        System.out.println("  Role check: " + admin.getRole());

        Flight sw100 = new Flight("SW100", jfk, lhr, 415);  // JFK→LHR ~7h
        Flight sw200 = new Flight("SW200", lhr, nrt, 680);  // LHR→NRT ~11h
        admin.addFlight(airline, sw100);
        admin.addFlight(airline, sw200);
        admin.addAircraft(airline, boeing777);
        sw100.addWeeklySchedule(new WeeklySchedule(1, "09:00"));
        sw200.addWeeklySchedule(new WeeklySchedule(3, "14:00"));
        Date dep1 = new Date(System.currentTimeMillis() + 48 * 3600 * 1000L); // +2 days
        Date dep2 = new Date(System.currentTimeMillis() + 60 * 3600 * 1000L); // +2.5 days
        FlightInstance fi1 = new FlightInstance(dep1, "B12", boeing777);
        FlightInstance fi2 = new FlightInstance(dep2, "C07", boeing777);
        sw100.addFlightInstance(fi1);
        sw200.addFlightInstance(fi2);
        boeing777.addFlightInstance(fi1);
        boeing777.addFlightInstance(fi2);
        System.out.println("  Flights registered: " + sw100 + "\n                      " + sw200);
        System.out.println("\n--- [3] Assign Pilot & Crew ---");
        Account pilotAcc = new Account("pilot01", "pw");
        Account crewAcc  = new Account("crew01",  "pw");

        Pilot pilot = new Pilot("Captain James Kirk", lhrAddr,
                "jkirk@skywave.com", "+44-555-0200", pilotAcc);
        Crew  crew  = new Crew("Sarah Connor", lhrAddr,
                "uzb777@skywave.com", "+44-555-0300", crewAcc);

        List<Person> staff = new ArrayList<>();
        staff.add(admin);
        staff.add(pilot);
        staff.add(crew);

        System.out.println("  Staff roster:");
        for (Person p : staff) {
            System.out.println("    → " + p.getRole() + ": " + p.getName());
        }
        fi1.assignPilot(pilot);
        fi1.assignCrew(crew);
        fi2.assignPilot(pilot);

        System.out.println("\n--- [4] Customer Registration ---");

        Account custAcc = new Account("cust001", "myPass");
        Address custAddr = new Address("123 Oak St", "Brooklyn", "NY", "11201", "USA");
        Customer customer = new Customer("Bob Smith", custAddr,
                "bob@email.com", "+1-555-9999",
                custAcc, "FF-BOB-12345");

        System.out.println("  Customer registered: " + customer);
        System.out.println("  Role: " + customer.getRole());

        System.out.println("\n--- [5] Search Flights ---");

        FlightSearchService searchService = new FlightSearchService(airline);
        List<Flight> results = searchService.searchFlights("JFK", "LHR");

        System.out.println("\n--- [6] Create Itinerary & Book Seats ---");

        Itinerary itinerary = new Itinerary(
                customer.getAccount().getId(), jfk, nrt, new Date());
        customer.addItinerary(itinerary);

        Passenger pax1 = new Passenger("Bob Smith",   "US123456", new Date());
        Passenger pax2 = new Passenger("Jane Smith",  "US789012", new Date());
        FlightSeat seat1 = new FlightSeat("25A", SeatType.EXTRA_LEG_ROOM,
                SeatClass.ECONOMY_PLUS, 599.99);
        FlightSeat seat2 = new FlightSeat("35B", SeatType.REGULAR,
                SeatClass.ECONOMY, 399.99);

        System.out.println("  Seat:");
        Seat genericSeat = seat1;
        System.out.println("  As Seat:       " + genericSeat);
        System.out.println("  As FlightSeat: " + seat1);
        ReservationService reservationService = new ReservationService();
        FlightReservation reservation = reservationService.createReservation(
                fi1,
                Arrays.asList(pax1, pax2),
                Arrays.asList(seat1, seat2),
                itinerary);

        System.out.println("\n--- [7] Payment Processing ---");

        Payment[] payments = {
            new CreditCardTransaction(101, 999.98,
                    "Bob Smith", "4111111111111111", "12/28"),
            new CheckTransaction(102, 999.98, "Chase Bank", "CHK-00456"),
            new CashTransaction(103, 999.98, 1100.00)
        };

        System.out.println("\n Processing same amount via 3 payment types:\n");
        for (Payment p : payments) {
            System.out.println("  -- " + p.getPaymentType() + " --");
            p.makeTransaction();
            System.out.println();
        }

        Payment chosenPayment = new CreditCardTransaction(
                104, 999.98, "Bob Smith", "4111111111111111", "12/28");
        reservationService.completeBooking(itinerary, chosenPayment, customer);

        System.out.println("\n--- [8] Notification System ---");

        NotificationService notifService = new NotificationService();
        List<Notification> notifications = new ArrayList<>();
        notifications.add(new EmailNotification(10,
                "Flight SW100 departs in 2 days from gate B12.",
                customer.getEmail()));
        notifications.add(new SmsNotification(11,
                "Reminder: SW100 departs JFK gate B12 at 09:00.",
                customer.getPhone()));
        notifications.add(new PostalNotification(12,
                "Your e-ticket for flight SW100 is enclosed.",
                custAddr));
        notifService.broadcastNotifications(notifications);

        System.out.println("\n--- [9] Flight Status Updates ---");
        fi1.updateStatus(FlightStatus.DEPARTED);
        fi1.updateStatus(FlightStatus.IN_AIR);

        System.out.println("\n--- [10] Cancel a Reservation ---");
        reservationService.cancelReservation(reservation, customer);

        System.out.println("\n--- [11] Admin Cancels a Flight ---");
        Notification flightCancelNote = new EmailNotification(20,
                "Flight SW200 has been cancelled.",
                customer.getEmail());
        notifService.sendNotification(flightCancelNote);
        fi2.cancel();

        System.out.println("            DEMO COMPLETE — SUMMARY         ");
        System.out.println("  Airline  : " + airline.getName());
        System.out.println("  Flights  : " + airline.getFlights().size());
        System.out.println("  Aircraft : " + airline.getAircraft().size());
        System.out.println("  Itinerary: " + itinerary);
        System.out.println("  Customer : " + customer.getName()
                + " | FF#: " + customer.getFrequentFlyerNumber());
    }
}
