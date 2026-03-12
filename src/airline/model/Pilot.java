package airline.model;
import java.util.ArrayList;
import java.util.List;

public class Pilot extends Person {
    private List<FlightInstance> assignedFlights;
    public Pilot(String name, Address address,
                 String email, String phone, Account account) {
        super(name, address, email, phone, account);
        this.assignedFlights = new ArrayList<>();
    }

    @Override
    public String getRole() { return "Pilot"; }
    public List<FlightInstance> getFlights() { return assignedFlights; }
    public void assignFlight(FlightInstance instance) {
        assignedFlights.add(instance);
        System.out.println("[Pilot] " + getName()
                + " assigned to flight instance departing "
                + instance.getDepartureTime());
    }
}
