package bus.model;

import java.util.ArrayList;
import java.util.List;

public class Bus {
    private int busId;
    private String busName;
    private String driverName;
    private String from;
    private String to;
    private String departureTime;
    private String duration;
    private int totalSeats;
    private double fare;
    private List<Seat> seats;

    public Bus(int busId, String busName, String driverName,
               String from, String to, String departureTime,
               String duration, int totalSeats, double fare) {
        this.busId         = busId;
        this.busName       = busName;
        this.driverName    = driverName;
        this.from          = from;
        this.to            = to;
        this.departureTime = departureTime;
        this.duration      = duration;
        this.totalSeats    = totalSeats;
        this.fare          = fare;
        this.seats         = new ArrayList<>();
        initSeats();
    }

    private void initSeats() {
        String[] types = {"Window", "Aisle", "Middle"};
        for (int i = 1; i <= totalSeats; i++) {
            seats.add(new Seat(i, types[(i - 1) % 3]));
        }
    }

    // ── getters ──────────────────────────────────────────────────
    public int    getBusId()         { return busId; }
    public String getBusName()       { return busName; }
    public String getDriverName()    { return driverName; }
    public String getFrom()          { return from; }
    public String getTo()            { return to; }
    public String getDepartureTime() { return departureTime; }
    public String getDuration()      { return duration; }
    public int    getTotalSeats()    { return totalSeats; }
    public double getFare()          { return fare; }
    public List<Seat> getSeats()     { return seats; }

    public int getAvailableSeats() {
        return (int) seats.stream().filter(s -> !s.isBooked()).count();
    }

    public void displaySeats() {
        System.out.println("\n  Seat map for " + busName + ":");
        System.out.println("  O=Available  X=Booked  (W=Window A=Aisle M=Middle)");
        for (int i = 0; i < seats.size(); i++) {
            System.out.print("  " + seats.get(i));
            if ((i + 1) % 4 == 0) System.out.println();
        }
        System.out.println();
    }

    public void displayInfo() {
        System.out.println("+-------------------------------------------------+");
        System.out.printf("| Bus ID      : %-32d|\n", busId);
        System.out.printf("| Bus Name    : %-32s|\n", busName);
        System.out.printf("| Driver      : %-32s|\n", driverName);
        System.out.printf("| Route       : %-15s  -->  %-10s|\n", from, to);
        System.out.printf("| Departure   : %-32s|\n", departureTime);
        System.out.printf("| Duration    : %-32s|\n", duration);
        System.out.printf("| Fare        : Rs. %-28.2f|\n", fare);
        System.out.printf("| Seats Avail : %-3d / %-27d|\n", getAvailableSeats(), totalSeats);
        System.out.println("+-------------------------------------------------+");
    }
}
