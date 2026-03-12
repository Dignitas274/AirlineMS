package airline.service;
import airline.enums.FlightStatus;
import airline.model.Airline;
import airline.model.Flight;
import airline.model.FlightInstance;

import java.util.ArrayList;
import java.util.List;

public class FlightSearchService {
    private Airline airline;
    public FlightSearchService(Airline airline) {
        this.airline = airline;
    }
    public List<Flight> searchFlights(String fromCode, String toCode) {
        System.out.println("\n[FlightSearch] Searching: "
                + fromCode + " → " + toCode);
        List<Flight> results = airline.searchFlights(fromCode, toCode);
        if (results.isEmpty()) {
            System.out.println("[FlightSearch] No flights found.");
        } else {
            System.out.println("[FlightSearch] Found " + results.size()
                    + " flight(s):");
            results.forEach(f -> System.out.println("   " + f));
        }
        return results;
    }

    public List<FlightInstance> getActiveInstances(Flight flight) {
        List<FlightInstance> active = new ArrayList<>();
        for (FlightInstance fi : flight.getInstances()) {
            if (fi.getStatus() != FlightStatus.CANCELLED) {
                active.add(fi);
            }
        }
        return active;
    }
}
