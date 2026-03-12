package airline.model;
import java.util.ArrayList;
import java.util.List;

public class Airline {
    private String        name;
    private String        code;
    private List<Flight>  flights;
    private List<Aircraft> aircraft;

    public Airline(String name, String code) {
        this.name     = name;
        this.code     = code;
        this.flights  = new ArrayList<>();
        this.aircraft = new ArrayList<>();
    }

    public List<Flight>  getFlights()  { return flights; }
    public List<Aircraft> getAircraft() { return aircraft; }
    public void addFlight(Flight flight)    { flights.add(flight); }
    public void addAircraft(Aircraft plane) { aircraft.add(plane); }

    public List<Flight> searchFlights(String fromCode, String toCode) {
        List<Flight> results = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getDeparture().getCode().equalsIgnoreCase(fromCode)
                    && f.getArrival().getCode().equalsIgnoreCase(toCode)) {
                results.add(f);
            }
        }
        return results;
    }

    public String getName() { return name; }
    public String getCode() { return code; }

    @Override
    public String toString() {
        return "Airline{name='" + name + "', code='" + code
                + "', flights=" + flights.size() + "}";
    }
}
