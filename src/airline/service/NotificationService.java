package airline.service;
import airline.model.notification.Notification;
import java.util.List;

public class NotificationService {
    public boolean sendNotification(Notification notification) {
        System.out.println("\n[NotificationService] Dispatching "
                + notification.getChannel() + " notification #"
                + notification.getNotificationId() + "...");
        return notification.send();
    }
    public void broadcastNotifications(List<Notification> notifications) {
        System.out.println("\n[NotificationService] Broadcasting to "
                + notifications.size() + " channel(s)...");
        for (Notification n : notifications) {
            sendNotification(n);
        }
    }
}
