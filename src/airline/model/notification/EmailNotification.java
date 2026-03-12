package airline.model.notification;

public class EmailNotification extends Notification {
    private String email;
    public EmailNotification(int notificationId, String content, String email) {
        super(notificationId, content);
        this.email = email;
    }

    @Override
    public boolean send() {
        System.out.println("[EMAIL] Sending to: " + email);
        System.out.println("[EMAIL] Message: " + getContent());
        System.out.println("[EMAIL] Email delivered successfully.");
        return true;
    }

    @Override
    public String getChannel() { return "Email"; }
    public String getEmail() { return email; }
}
