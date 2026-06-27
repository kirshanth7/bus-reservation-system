package bus.service;

import bus.db.BusDAO;
import bus.model.Bus;
import bus.util.InputValidator;

import java.util.List;
import java.util.Scanner;

public class BusService {

    private final Scanner sc = new Scanner(System.in);

    public void addBus() {
        System.out.println("\n========== ADD NEW BUS ==========");
        int    busId      = InputValidator.getInt(sc,      "Bus ID        : ");
        String busName    = InputValidator.getNonEmpty(sc, "Bus Name      : ");
        String driver     = InputValidator.getNonEmpty(sc, "Driver Name   : ");
        String from       = InputValidator.getNonEmpty(sc, "From City     : ");
        String to         = InputValidator.getNonEmpty(sc, "To City       : ");
        String departure  = InputValidator.getNonEmpty(sc, "Departure Time: ");
        String duration   = InputValidator.getNonEmpty(sc, "Duration      : ");
        int    seats      = InputValidator.getInt(sc,      "Total Seats   : ");
        double fare       = InputValidator.getDouble(sc,   "Fare (Rs.)    : ");

        Bus bus = new Bus(busId, busName, driver, from, to, departure, duration, seats, fare);
        BusDAO.saveBus(bus);
        System.out.println("  ✅ Bus '" + busName + "' added successfully.");
    }

    public void viewAllBuses() {
        System.out.println("\n========== ALL BUSES ==========");
        List<Bus> buses = BusDAO.getAllBuses();
        if (buses.isEmpty()) System.out.println("  No buses found.");
        else buses.forEach(Bus::displayInfo);
    }
}
