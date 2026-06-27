package bus.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {
    private static int counter = 1000;

    private String bookingNumber;
    private Bus       bus;
    private Passenger passenger;
    private int       seatNumber;
    private String    travelDate;
    private double    amountPaid;
    private String    bookedAt;
    private boolean   cancelled;

    public Booking(Bus bus, Passenger passenger, int seatNumber,
                   String travelDate, double amountPaid) {
        this.bookingNumber = "BK" + (++counter);
        this.bus           = bus;
        this.passenger     = passenger;
        this.seatNumber    = seatNumber;
        this.travelDate    = travelDate;
        this.amountPaid    = amountPaid;
        this.bookedAt      = LocalDateTime.now()
                               .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
        this.cancelled     = false;
    }

    public String    getBookingNumber() { return bookingNumber; }
    public Bus       getBus()           { return bus; }
    public Passenger getPassenger()     { return passenger; }
    public int       getSeatNumber()    { return seatNumber; }
    public String    getTravelDate()    { return travelDate; }
    public double    getAmountPaid()    { return amountPaid; }
    public boolean   isCancelled()      { return cancelled; }
    public void      setCancelled(boolean c) { this.cancelled = c; }

    public void printTicket() {
        System.out.println("\n============================================");
        System.out.println("          ** BUS TICKET / RECEIPT **       ");
        System.out.println("============================================");
        System.out.printf(" Booking No  : %s%n", bookingNumber);
        System.out.printf(" Status      : %s%n", cancelled ? "CANCELLED" : "CONFIRMED");
        System.out.println("--------------------------------------------");
        System.out.printf(" Passenger   : %s%n", passenger.getName());
        System.out.printf(" Phone       : %s%n", passenger.getPhone());
        System.out.printf(" Email       : %s%n", passenger.getEmail());
        System.out.printf(" Age / Gender: %d / %s%n", passenger.getAge(), passenger.getGender());
        System.out.println("--------------------------------------------");
        System.out.printf(" Bus         : %s (ID: %d)%n", bus.getBusName(), bus.getBusId());
        System.out.printf(" Driver      : %s%n", bus.getDriverName());
        System.out.printf(" From        : %s%n", bus.getFrom());
        System.out.printf(" To          : %s%n", bus.getTo());
        System.out.printf(" Travel Date : %s%n", travelDate);
        System.out.printf(" Departure   : %s%n", bus.getDepartureTime());
        System.out.printf(" Duration    : %s%n", bus.getDuration());
        System.out.printf(" Seat No     : %d%n", seatNumber);
        System.out.println("--------------------------------------------");
        System.out.printf(" Fare Paid   : Rs. %.2f%n", amountPaid);
        System.out.printf(" Booked At   : %s%n", bookedAt);
        System.out.println("============================================\n");
    }
}
