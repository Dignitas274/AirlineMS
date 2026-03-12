package airline.model;
import java.util.Date;

public class WeeklySchedule {
    private int    dayOfWeek;
    private String departureTime;
    public WeeklySchedule(int dayOfWeek, String departureTime) {
        this.dayOfWeek     = dayOfWeek;
        this.departureTime = departureTime;
    }
    public int    getDayOfWeek()     { return dayOfWeek; }
    public String getDepartureTime() { return departureTime; }

    @Override
    public String toString() {
        String[] days = {"", "Monday", "Tuesday", "Wednesday",
                "Thursday", "Friday", "Saturday", "Sunday"};
        return "WeeklySchedule{day=" + days[dayOfWeek]
                + ", time=" + departureTime + "}";
    }
}
