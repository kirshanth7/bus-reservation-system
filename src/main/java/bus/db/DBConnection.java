package bus.db;

import java.sql.*;

public class DBConnection {

    private static final String DB_URL = "jdbc:sqlite:bus_reservation.db";
    private static Connection conn;

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            conn = DriverManager.getConnection(DB_URL);
        }
        return conn;
    }

    public static void initDB() {
        String createBuses =
            "CREATE TABLE IF NOT EXISTS buses (" +
            " bus_id INTEGER PRIMARY KEY," +
            " bus_name TEXT NOT NULL," +
            " driver_name TEXT," +
            " from_city TEXT," +
            " to_city TEXT," +
            " departure TEXT," +
            " duration TEXT," +
            " total_seats INTEGER," +
            " fare REAL)";

        String createBookings =
            "CREATE TABLE IF NOT EXISTS bookings (" +
            " booking_number TEXT PRIMARY KEY," +
            " bus_id INTEGER," +
            " passenger_name TEXT," +
            " passenger_phone TEXT," +
            " passenger_email TEXT," +
            " passenger_age INTEGER," +
            " passenger_gender TEXT," +
            " seat_number INTEGER," +
            " travel_date TEXT," +
            " amount_paid REAL," +
            " booked_at TEXT," +
            " cancelled INTEGER DEFAULT 0)";

        String createSeats =
            "CREATE TABLE IF NOT EXISTS seats (" +
            " bus_id INTEGER," +
            " seat_number INTEGER," +
            " seat_type TEXT," +
            " booked INTEGER DEFAULT 0," +
            " travel_date TEXT," +
            " PRIMARY KEY (bus_id, seat_number, travel_date))";

        try (Connection c = getConnection(); Statement st = c.createStatement()) {
            st.execute(createBuses);
            st.execute(createBookings);
            st.execute(createSeats);
            System.out.println("[DB] Tables ready.");
        } catch (SQLException e) {
            System.err.println("[DB ERROR] " + e.getMessage());
        }
    }

    public static void close() {
        try { if (conn != null) conn.close(); }
        catch (SQLException ignored) {}
    }
}
