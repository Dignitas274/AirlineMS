package airline.model;

public class FrontDeskOfficer extends Person {
    public FrontDeskOfficer(String name, Address address,
                            String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }

    @Override
    public String getRole() { return "FrontDeskOfficer"; }

    public boolean createItinerary(Customer customer,
                                   Airport startingAirport,
                                   Airport finalAirport) {
        Itinerary itinerary = new Itinerary(
                customer.getAccount().getId(),
                startingAirport,
                finalAirport,
                new java.util.Date());
        customer.addItinerary(itinerary);
        System.out.println("[FrontDeskOfficer] " + getName()
                + " created itinerary for " + customer.getName());
        return true;
    }
}
