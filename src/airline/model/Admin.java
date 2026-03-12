package airline.model;
import java.util.List;

public class Admin extends Person {
    public Admin(String name, Address address,
                 String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }

    @Override
    public String getRole() { return "Admin"; }
    public boolean addAircraft(Airline airline, Aircraft aircraft) {
        System.out.println("[Admin] " + getName()
                + " added aircraft: " + aircraft.getName());
        airline.addAircraft(aircraft);
        return true;
    }

    public boolean addFlight(Airline airline, Flight flight) {
        System.out.println("[Admin] " + getName()
                + " added flight: " + flight.getFlightNumber());
        airline.addFlight(flight);
        return true;
    }

    public boolean blockUser(Account account) {
        account.setStatus(airline.enums.AccountStatus.BLOCKED);
        System.out.println("[Admin] " + getName()
                + " blocked account: " + account.getId());
        return true;
    }
}
