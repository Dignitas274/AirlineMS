package airline.model.notification;
import airline.model.Address;

public class PostalNotification extends Notification {
    private Address address;
    public PostalNotification(int notificationId, String content, Address address) {
        super(notificationId, content);
        this.address = address;
    }

    @Override
    public boolean send() {
        System.out.println("[POSTAL] Sending physical mail to:");
        System.out.println("         " + address);
        System.out.println("[POSTAL] Content: " + getContent());
        System.out.println("[POSTAL] Letter dispatched via postal service.");
        return true;
    }

    @Override
    public String getChannel() { return "Postal"; }
    public Address getAddress() { return address; }
}
