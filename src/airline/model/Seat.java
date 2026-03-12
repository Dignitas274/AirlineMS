package airline.model;
import airline.enums.SeatClass;
import airline.enums.SeatType;

public class Seat {
    private String    seatNumber;  // e.g., "12A"
    private SeatType  type;
    private SeatClass seatClass;
    public Seat(String seatNumber, SeatType type, SeatClass seatClass) {
        this.seatNumber = seatNumber;
        this.type       = type;
        this.seatClass  = seatClass;
    }
    public String    getSeatNumber() { return seatNumber; }
    public SeatType  getSeatType()   { return type; }
    public SeatClass getSeatClass()  { return seatClass; }

    @Override
    public String toString() {
        return "Seat[" + seatNumber + " | " + seatClass + " | " + type + "]";
    }
}
