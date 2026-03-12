package airline.model.notification;

import java.util.Date;

public abstract class Notification {
    private int    notificationId;
    private Date   createdOn;
    private String content;
    protected Notification(int notificationId, String content) {
        this.notificationId = notificationId;
        this.content        = content;
        this.createdOn      = new Date();
    }

    public abstract boolean send();
    public abstract String getChannel();
    public int    getNotificationId() { return notificationId; }
    public Date   getCreatedOn()      { return createdOn; }
    public String getContent()        { return content; }

    @Override
    public String toString() {
        return getChannel() + "Notification{id=" + notificationId
                + ", content='" + content + "'}";
    }
}
