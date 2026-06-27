package bus.model;

public class Seat {
    private int seatNumber;
    private String type;   // "Window" / "Aisle" / "Middle"
    private boolean booked;

    public Seat(int seatNumber, String type) {
        this.seatNumber = seatNumber;
        this.type = type;
        this.booked = false;
    }

    public int     getSeatNumber() { return seatNumber; }
    public String  getType()       { return type; }
    public boolean isBooked()      { return booked; }
    public void    setBooked(boolean b) { this.booked = b; }

    @Override
    public String toString() {
        return "[" + seatNumber + "-" + type.charAt(0) + ":" + (booked ? "X" : "O") + "]";
    }
}
