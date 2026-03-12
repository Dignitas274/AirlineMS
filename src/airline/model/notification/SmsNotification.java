package airline.model.notification;

public class SmsNotification extends Notification {
    private String phoneNumber;
    public SmsNotification(int notificationId, String content, String phoneNumber) {
        super(notificationId, content);
        this.phoneNumber = phoneNumber;
    }

    @Override
    public boolean send() {
        System.out.println("[SMS] Sending text to: " + phoneNumber);
        System.out.println("[SMS] Message: " + getContent());
        System.out.println("[SMS] SMS delivered successfully.");
        return true;
    }

    @Override
    public String getChannel() { return "SMS"; }
    public String getPhoneNumber() { return phoneNumber; }
}
