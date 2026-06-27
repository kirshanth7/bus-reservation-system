package bus.service;

import bus.db.BookingDAO;
import bus.db.BusDAO;
import bus.model.*;
import bus.util.EmailService;
import bus.util.InputValidator;

import java.util.List;
import java.util.Scanner;

public class ReservationService {

    private final Scanner sc = new Scanner(System.in);

    // ── 1. Book a ticket ────────────────────────────────────────────────────
    public void bookTicket() {
        System.out.println("\n========== BOOK A TICKET ==========");

        // pick travel date first so we can show live seat availability
        String travelDate = InputValidator.getDate(sc, "Enter travel date (DD-MM-YYYY): ");

        List<Bus> buses = BusDAO.getAllBuses();
        if (buses.isEmpty()) {
            System.out.println("  No buses available. Please add buses first.");
            return;
        }

        System.out.println("\nAvailable Buses:");
        buses.forEach(Bus::displayInfo);

        int busId = InputValidator.getInt(sc, "Enter Bus ID: ");
        Bus bus = BusDAO.getBusById(busId);
        if (bus == null) { System.out.println("  ⚠ Bus not found."); return; }

        // Show seat availability for chosen date
        List<Integer> bookedSeats = BookingDAO.getBookedSeats(busId, travelDate);
        bus.getSeats().forEach(s -> s.setBooked(bookedSeats.contains(s.getSeatNumber())));
        bus.displaySeats();

        int available = bus.getAvailableSeats();
        if (available == 0) { System.out.println("  ⚠ No seats available on this date."); return; }

        int seatNo = InputValidator.getInt(sc, "Enter seat number (1-" + bus.getTotalSeats() + "): ");
        if (seatNo < 1 || seatNo > bus.getTotalSeats()) {
            System.out.println("  ⚠ Invalid seat number."); return;
        }
        if (bookedSeats.contains(seatNo)) {
            System.out.println("  ⚠ Seat " + seatNo + " is already booked."); return;
        }

        // Passenger details
        System.out.println("\n-- Passenger Details --");
        String name   = InputValidator.getNonEmpty(sc, "Name        : ");
        String phone  = InputValidator.getPhone(sc,    "Phone (10d) : ");
        String email  = InputValidator.getEmail(sc,    "Email       : ");
        int    age    = InputValidator.getInt(sc,      "Age         : ");
        String gender = InputValidator.getGender(sc,   "Gender      ");

        Passenger passenger = new Passenger(name, phone, email, age, gender);
        Booking booking = new Booking(bus, passenger, seatNo, travelDate, bus.getFare());

        BookingDAO.saveBooking(booking);
        booking.printTicket();
        EmailService.sendConfirmation(booking);
        System.out.println("  ✅ Booking successful! Your booking number: " + booking.getBookingNumber());
    }

    // ── 2. Cancel a booking ─────────────────────────────────────────────────
    public void cancelBooking() {
        System.out.println("\n========== CANCEL BOOKING ==========");
        String bkNo = InputValidator.getNonEmpty(sc, "Enter Booking Number (e.g. BK1001): ");
        Booking b = BookingDAO.getBookingByNumber(bkNo);
        if (b == null)        { System.out.println("  ⚠ Booking not found."); return; }
        if (b.isCancelled())  { System.out.println("  ⚠ Already cancelled."); return; }

        System.out.println("\nBooking found:");
        b.printTicket();
        System.out.print("Confirm cancellation? (Y/N): ");
        String confirm = sc.nextLine().trim().toUpperCase();
        if (!confirm.equals("Y")) { System.out.println("  Cancellation aborted."); return; }

        boolean ok = BookingDAO.cancelBooking(bkNo);
        if (ok) {
            b.setCancelled(true);
            EmailService.sendCancellation(b);
            System.out.println("  ✅ Booking " + bkNo + " cancelled successfully.");
        } else {
            System.out.println("  ⚠ Cancellation failed. Please try again.");
        }
    }

    // ── 3. View all bookings ────────────────────────────────────────────────
    public void viewAllBookings() {
        System.out.println("\n========== ALL BOOKINGS ==========");
        List<Booking> bookings = BookingDAO.getAllBookings();
        if (bookings.isEmpty()) { System.out.println("  No bookings found."); return; }
        bookings.forEach(Booking::printTicket);
    }

    // ── 4. Search booking by number ────────────────────────────────────────
    public void searchBooking() {
        System.out.println("\n========== SEARCH BOOKING ==========");
        String bkNo = InputValidator.getNonEmpty(sc, "Enter Booking Number: ");
        Booking b = BookingDAO.getBookingByNumber(bkNo);
        if (b == null) System.out.println("  ⚠ Booking not found.");
        else           b.printTicket();
    }

    // ── 5. Check available seats by date ───────────────────────────────────
    public void checkSeatsByDate() {
        System.out.println("\n========== CHECK SEATS BY DATE ==========");
        String date = InputValidator.getDate(sc, "Enter date (DD-MM-YYYY): ");
        List<Bus> buses = BusDAO.getAllBuses();
        if (buses.isEmpty()) { System.out.println("  No buses found."); return; }

        for (Bus bus : buses) {
            List<Integer> booked = BookingDAO.getBookedSeats(bus.getBusId(), date);
            bus.getSeats().forEach(s -> s.setBooked(booked.contains(s.getSeatNumber())));
            System.out.printf("\n  Bus %-3d | %-20s | %s → %s | Available: %d/%d%n",
                bus.getBusId(), bus.getBusName(), bus.getFrom(), bus.getTo(),
                bus.getAvailableSeats(), bus.getTotalSeats());
            bus.displaySeats();
        }
    }
}
