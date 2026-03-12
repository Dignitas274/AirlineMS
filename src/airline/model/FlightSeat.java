package airline.model;
import airline.enums.SeatClass;
import airline.enums.SeatType;

public class FlightSeat extends Seat {
    private double fare;
    private String reservationNumber;
    public FlightSeat(String seatNumber, SeatType type,
                      SeatClass seatClass, double fare) {
        super(seatNumber, type, seatClass);
        this.fare = fare;
    }
    public double getFare() { return fare; }
    public String getReservationNumber()    { return reservationNumber; }
    public void   setReservationNumber(String rn) { this.reservationNumber = rn; }

    @Override
    public String toString() {
        return "FlightSeat[" + getSeatNumber()
                + " | " + getSeatClass()
                + " | " + getSeatType()
                + " | $" + String.format("%.2f", fare) + "]";
    }
}
