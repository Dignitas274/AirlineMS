package airline.model;
import java.util.ArrayList;
import java.util.List;

public class Aircraft {
    private String              name;
    private String              model;
    private int                 manufacturingYear;
    private List<Seat>          seats;
    private List<FlightInstance> flightInstances;

    public Aircraft(String name, String model, int manufacturingYear) {
        this.name              = name;
        this.model             = model;
        this.manufacturingYear = manufacturingYear;
        this.seats             = new ArrayList<>();
        this.flightInstances   = new ArrayList<>();
    }

    public void addSeat(Seat seat)              { seats.add(seat); }
    public void addFlightInstance(FlightInstance fi) { flightInstances.add(fi); }


    public List<FlightInstance> getFlights()    { return flightInstances; }
    public List<Seat>           getSeats()      { return seats; }

    public String getName()             { return name; }
    public String getModel()            { return model; }
    public int    getManufacturingYear(){ return manufacturingYear; }

    @Override
    public String toString() {
        return "Aircraft{name='" + name + "', model='" + model
                + "', year=" + manufacturingYear + "}";
    }
}
