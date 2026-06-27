package bus.db;

import bus.model.Booking;
import bus.model.Bus;
import bus.model.Passenger;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public static void saveBooking(Booking b) {
        String sql = "INSERT INTO bookings VALUES(?,?,?,?,?,?,?,?,?,?,?,0)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, b.getBookingNumber());
            ps.setInt(2,    b.getBus().getBusId());
            ps.setString(3, b.getPassenger().getName());
            ps.setString(4, b.getPassenger().getPhone());
            ps.setString(5, b.getPassenger().getEmail());
            ps.setInt(6,    b.getPassenger().getAge());
            ps.setString(7, b.getPassenger().getGender());
            ps.setInt(8,    b.getSeatNumber());
            ps.setString(9, b.getTravelDate());
            ps.setDouble(10,b.getAmountPaid());

            // booked_at via reflection workaround — store current timestamp
            ps.setString(11, java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
            ps.executeUpdate();
        } catch (SQLException e) { System.err.println("[DB] saveBooking: " + e.getMessage()); }
    }

    public static boolean cancelBooking(String bookingNumber) {
        String sql = "UPDATE bookings SET cancelled=1 WHERE booking_number=? AND cancelled=0";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, bookingNumber);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[DB] cancelBooking: " + e.getMessage());
            return false;
        }
    }

    public static Booking getBookingByNumber(String bookingNumber) {
        String sql = "SELECT b.*, bs.bus_name, bs.driver_name, bs.from_city, bs.to_city," +
                     " bs.departure, bs.duration, bs.total_seats, bs.fare" +
                     " FROM bookings b JOIN buses bs ON b.bus_id=bs.bus_id" +
                     " WHERE b.booking_number=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, bookingNumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapBooking(rs);
        } catch (SQLException e) { System.err.println("[DB] getBooking: " + e.getMessage()); }
        return null;
    }

    public static List<Booking> getAllBookings() {
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT b.*, bs.bus_name, bs.driver_name, bs.from_city, bs.to_city," +
                     " bs.departure, bs.duration, bs.total_seats, bs.fare" +
                     " FROM bookings b JOIN buses bs ON b.bus_id=bs.bus_id";
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapBooking(rs));
        } catch (SQLException e) { System.err.println("[DB] getAllBookings: " + e.getMessage()); }
        return list;
    }

    private static Booking mapBooking(ResultSet rs) throws SQLException {
        Bus bus = new Bus(
            rs.getInt("bus_id"), rs.getString("bus_name"),
            rs.getString("driver_name"), rs.getString("from_city"),
            rs.getString("to_city"), rs.getString("departure"),
            rs.getString("duration"), rs.getInt("total_seats"), rs.getDouble("fare"));

        Passenger p = new Passenger(
            rs.getString("passenger_name"), rs.getString("passenger_phone"),
            rs.getString("passenger_email"), rs.getInt("passenger_age"),
            rs.getString("passenger_gender"));

        Booking bk = new Booking(bus, p, rs.getInt("seat_number"),
                                 rs.getString("travel_date"), rs.getDouble("amount_paid"));
        // Re-apply booking number from DB
        try {
            java.lang.reflect.Field f = Booking.class.getDeclaredField("bookingNumber");
            f.setAccessible(true);
            f.set(bk, rs.getString("booking_number"));
        } catch (Exception ignored) {}

        if (rs.getInt("cancelled") == 1) bk.setCancelled(true);
        return bk;
    }

    /** Return booked seat numbers for a bus on a specific travel date */
    public static List<Integer> getBookedSeats(int busId, String travelDate) {
        List<Integer> seats = new ArrayList<>();
        String sql = "SELECT seat_number FROM bookings WHERE bus_id=? AND travel_date=? AND cancelled=0";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, busId);
            ps.setString(2, travelDate);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) seats.add(rs.getInt("seat_number"));
        } catch (SQLException e) { System.err.println("[DB] getBookedSeats: " + e.getMessage()); }
        return seats;
    }
}
