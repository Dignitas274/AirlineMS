package airline.model;
import java.util.ArrayList;
import java.util.List;

public class Flight {
    private String               flightNumber;
    private Airport              departure;
    private Airport              arrival;
    private int                  durationInMinutes;
    private List<WeeklySchedule> weeklySchedules;
    private List<CustomSchedule> customSchedules;
    private List<FlightInstance> flightInstances;

    public Flight(String flightNumber, Airport departure,
                  Airport arrival, int durationInMinutes) {
        this.flightNumber      = flightNumber;
        this.departure         = departure;
        this.arrival           = arrival;
        this.durationInMinutes = durationInMinutes;
        this.weeklySchedules   = new ArrayList<>();
        this.customSchedules   = new ArrayList<>();
        this.flightInstances   = new ArrayList<>();
    }

    public void addWeeklySchedule(WeeklySchedule ws) { weeklySchedules.add(ws); }
    public void addCustomSchedule(CustomSchedule cs) { customSchedules.add(cs); }
    public void addFlightInstance(FlightInstance fi) {
        flightInstances.add(fi);
    }
    public boolean addFlightSchedule(WeeklySchedule ws) {
        weeklySchedules.add(ws);
        System.out.println("[Flight] Weekly schedule added to " + flightNumber);
        return true;
    }

    public List<FlightInstance> getInstances() { return flightInstances; }
    public boolean cancel() {
        for (FlightInstance fi : flightInstances) {
            fi.cancel();
        }
        System.out.println("[Flight] All instances of " + flightNumber + " cancelled.");
        return true;
    }

    public String               getFlightNumber()     { return flightNumber; }
    public Airport              getDeparture()         { return departure; }
    public Airport              getArrival()           { return arrival; }
    public int                  getDurationInMinutes() { return durationInMinutes; }
    public List<WeeklySchedule> getWeeklySchedules()  { return weeklySchedules; }
    public List<CustomSchedule> getCustomSchedules()  { return customSchedules; }

    @Override
    public String toString() {
        return "Flight{" + flightNumber + ": "
                + departure.getCode() + " → " + arrival.getCode()
                + ", " + durationInMinutes + " min}";
    }
}
