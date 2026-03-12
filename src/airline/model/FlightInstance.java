package airline.model;
import airline.enums.FlightStatus;
import airline.model.notification.Notification;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class FlightInstance {
    private Date         departureTime;
    private String       gate;
    private FlightStatus status;
    private Aircraft     aircraft;
    private List<Pilot> pilots;
    private List<Crew>  crewMembers;
    private List<FlightReservation> reservations;

    public FlightInstance(Date departureTime, String gate, Aircraft aircraft) {
        this.departureTime = departureTime;
        this.gate          = gate;
        this.aircraft      = aircraft;
        this.status        = FlightStatus.SCHEDULED;
        this.pilots        = new ArrayList<>();
        this.crewMembers   = new ArrayList<>();
        this.reservations  = new ArrayList<>();
    }

    public boolean cancel() {
        this.status = FlightStatus.CANCELLED;
        System.out.println("[FlightInstance] Flight departing " + departureTime
                + " at gate " + gate + " has been CANCELLED.");
        return true;
    }

    public void updateStatus(FlightStatus newStatus) {
        System.out.println("[FlightInstance] Status changed: "
                + this.status + " → " + newStatus);
        this.status = newStatus;
    }

    public void assignPilot(Pilot pilot) {
        pilots.add(pilot);
        pilot.assignFlight(this);
    }

    public void assignCrew(Crew crew) {
        crewMembers.add(crew);
        crew.assignFlight(this);
    }

    public void addReservation(FlightReservation reservation) {
        reservations.add(reservation);
    }

    public int getAvailableSeatCount() {
        int reservedCount = reservations.stream()
                .mapToInt(r -> r.getPassengers().size())
                .sum();
        return aircraft.getSeats().size() - reservedCount;
    }

    public Date                  getDepartureTime() { return departureTime; }
    public String                getGate()          { return gate; }
    public FlightStatus          getStatus()        { return status; }
    public Aircraft              getAircraft()      { return aircraft; }
    public List<Pilot>           getPilots()        { return pilots; }
    public List<Crew>            getCrewMembers()   { return crewMembers; }
    public List<FlightReservation> getReservations(){ return reservations; }

    @Override
    public String toString() {
        return "FlightInstance{dep=" + departureTime
                + ", gate='" + gate + "', status=" + status + "}";
    }
}
