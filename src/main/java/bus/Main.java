package bus;

import bus.db.BusDAO;
import bus.db.DBConnection;
import bus.model.Bus;
import bus.service.BusService;
import bus.service.ReservationService;
import bus.util.InputValidator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Init DB
        DBConnection.initDB();
        seedSampleData();

        BusService        busService = new BusService();
        ReservationService resService = new ReservationService();
        Scanner sc = new Scanner(System.in);

        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║   JAVA BUS RESERVATION SYSTEM  v2.0 ║");
        System.out.println("╚══════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = InputValidator.getInt(sc, "Enter choice: ");
            switch (choice) {
                case 1  -> busService.viewAllBuses();
                case 2  -> resService.bookTicket();
                case 3  -> resService.cancelBooking();
                case 4  -> resService.searchBooking();
                case 5  -> resService.viewAllBookings();
                case 6  -> busService.addBus();
                case 7  -> resService.checkSeatsByDate();
                case 0  -> { running = false; System.out.println("\n  Goodbye! 👋"); }
                default -> System.out.println("  ⚠ Invalid option. Try again.");
            }
        }
        DBConnection.close();
    }

    private static void printMenu() {
        System.out.println("\n┌─────────────────────────────────┐");
        System.out.println("│            MAIN MENU            │");
        System.out.println("├─────────────────────────────────┤");
        System.out.println("│  1. View All Buses               │");
        System.out.println("│  2. Book a Ticket                │");
        System.out.println("│  3. Cancel Booking               │");
        System.out.println("│  4. Search Booking               │");
        System.out.println("│  5. View All Bookings            │");
        System.out.println("│  6. Add New Bus                  │");
        System.out.println("│  7. Check Seats by Date          │");
        System.out.println("│  0. Exit                         │");
        System.out.println("└─────────────────────────────────┘");
    }

    private static void seedSampleData() {
        if (!BusDAO.getAllBuses().isEmpty()) return; // already seeded
        System.out.println("[DB] Seeding sample buses...");
        Bus[] sample = {
            new Bus(1, "KPN Travels",    "Rajan Kumar",   "Chennai",    "Coimbatore",  "06:00 AM", "5h 30m", 40, 450.00),
            new Bus(2, "SRS Travels",    "Murugan S",     "Chennai",    "Madurai",     "08:00 AM", "7h 00m", 36, 550.00),
            new Bus(3, "Parveen Travels","Selvam R",      "Coimbatore", "Chennai",     "10:00 PM", "5h 30m", 40, 430.00),
            new Bus(4, "Orange Tours",   "Arjun Ravi",    "Chennai",    "Bangalore",   "09:00 PM", "6h 00m", 45, 620.00),
            new Bus(5, "VRL Travels",    "Ganesh Kumar",  "Madurai",    "Chennai",     "11:00 PM", "7h 00m", 36, 520.00)
        };
        for (Bus b : sample) BusDAO.saveBus(b);
        System.out.println("[DB] 5 sample buses added.");
    }
}
