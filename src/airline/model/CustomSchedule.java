package airline.model;
import java.util.Date;

public class CustomSchedule {
    private Date   customDate;
    private String departureTime;   // "HH:mm" format

    public CustomSchedule(Date customDate, String departureTime) {
        this.customDate    = customDate;
        this.departureTime = departureTime;
    }

    public Date   getCustomDate()    { return customDate; }
    public String getDepartureTime() { return departureTime; }

    @Override
    public String toString() {
        return "CustomSchedule{date=" + customDate
                + ", time=" + departureTime + "}";
    }
}
