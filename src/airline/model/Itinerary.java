package airline.model;
import airline.model.payment.Payment;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Itinerary {
    private String                  customerId;
    private Airport                 startingAirport;
    private Airport                 finalAirport;
    private Date                    creationDate;
    private List<FlightReservation> reservations;
    public Itinerary(String customerId, Airport startingAirport,
                     Airport finalAirport, Date creationDate) {
        this.customerId      = customerId;
        this.startingAirport = startingAirport;
        this.finalAirport    = finalAirport;
        this.creationDate    = creationDate;
        this.reservations    = new ArrayList<>();
    }

    public List<FlightReservation> getReservations() { return reservations; }
    public void addReservation(FlightReservation reservation) {
        reservations.add(reservation);
    }
    public boolean makeReservation() {
        if (reservations.isEmpty()) {
            System.out.println("[Itinerary] No reservations to confirm.");
            return false;
        }
        for (FlightReservation r : reservations) {
            r.confirm();
        }
        System.out.println("[Itinerary] All " + reservations.size()
                + " reservation(s) confirmed for customer: " + customerId);
        return true;
    }

    public boolean makePayment(Payment payment) {
        System.out.println("[Itinerary] Processing payment via "
                + payment.getClass().getSimpleName() + "...");
        boolean success = payment.makeTransaction();
        if (success) {
            System.out.println("[Itinerary] Payment SUCCESSFUL. Total: $"
                    + String.format("%.2f", payment.getAmount()));
        } else {
            System.out.println("[Itinerary] Payment FAILED.");
        }
        return success;
    }

    public void cancel() {
        for (FlightReservation r : reservations) {
            r.cancel();
        }
        System.out.println("[Itinerary] Itinerary cancelled for customer: " + customerId);
    }

    public String  getCustomerId()      { return customerId; }
    public Airport getStartingAirport() { return startingAirport; }
    public Airport getFinalAirport()    { return finalAirport; }
    public Date    getCreationDate()    { return creationDate; }

    @Override
    public String toString() {
        return "Itinerary{customer=" + customerId
                + ", " + startingAirport.getCode()
                + " → " + finalAirport.getCode()
                + ", legs=" + reservations.size() + "}";
    }
}
