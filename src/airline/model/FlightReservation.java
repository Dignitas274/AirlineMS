package airline.model;
import airline.enums.ReservationStatus;

import java.util.*;

public class FlightReservation {
    private String                    reservationNumber;
    private FlightInstance            flight;
    private Map<Passenger, FlightSeat> seatMap;         // passenger → assigned seat
    private Date                      creationDate;
    private ReservationStatus         status;

    public FlightReservation(String reservationNumber, FlightInstance flight) {
        this.reservationNumber = reservationNumber;
        this.flight            = flight;
        this.seatMap           = new LinkedHashMap<>();
        this.creationDate      = new Date();
        this.status            = ReservationStatus.REQUESTED;
    }

    public void assignSeat(Passenger passenger, FlightSeat seat) {
        seatMap.put(passenger, seat);
        seat.setReservationNumber(reservationNumber);
        System.out.println("[Reservation " + reservationNumber + "] "
                + passenger.getName() + " → " + seat);
    }

    public static FlightReservation fetchReservationDetails(String reservationNumber) {
        System.out.println("[System] Fetching reservation: " + reservationNumber);
        return null;
    }

    public List<Passenger> getPassengers() {
        return new ArrayList<>(seatMap.keySet());
    }

    public void confirm() {
        this.status = ReservationStatus.CONFIRMED;
        System.out.println("[Reservation " + reservationNumber + "] CONFIRMED.");
    }

    public void cancel() {
        this.status = ReservationStatus.CANCELLED;
        System.out.println("[Reservation " + reservationNumber + "] CANCELLED.");
    }

    public String                     getReservationNumber() { return reservationNumber; }
    public FlightInstance             getFlight()            { return flight; }
    public Map<Passenger, FlightSeat> getSeatMap()           { return seatMap; }
    public Date                       getCreationDate()      { return creationDate; }
    public ReservationStatus          getStatus()            { return status; }

    @Override
    public String toString() {
        return "FlightReservation{#" + reservationNumber
                + ", passengers=" + getPassengers().size()
                + ", status=" + status + "}";
    }
}
