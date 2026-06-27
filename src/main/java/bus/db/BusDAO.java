package bus.db;

import bus.model.Bus;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BusDAO {

    public static void saveBus(Bus bus) {
        String sql = "INSERT OR IGNORE INTO buses VALUES(?,?,?,?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1,    bus.getBusId());
            ps.setString(2, bus.getBusName());
            ps.setString(3, bus.getDriverName());
            ps.setString(4, bus.getFrom());
            ps.setString(5, bus.getTo());
            ps.setString(6, bus.getDepartureTime());
            ps.setString(7, bus.getDuration());
            ps.setInt(8,    bus.getTotalSeats());
            ps.setDouble(9, bus.getFare());
            ps.executeUpdate();
        } catch (SQLException e) { System.err.println("[DB] saveBus: " + e.getMessage()); }
    }

    public static List<Bus> getAllBuses() {
        List<Bus> list = new ArrayList<>();
        String sql = "SELECT * FROM buses";
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Bus(
                    rs.getInt("bus_id"),
                    rs.getString("bus_name"),
                    rs.getString("driver_name"),
                    rs.getString("from_city"),
                    rs.getString("to_city"),
                    rs.getString("departure"),
                    rs.getString("duration"),
                    rs.getInt("total_seats"),
                    rs.getDouble("fare")));
            }
        } catch (SQLException e) { System.err.println("[DB] getAllBuses: " + e.getMessage()); }
        return list;
    }

    public static Bus getBusById(int id) {
        String sql = "SELECT * FROM buses WHERE bus_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Bus(
                    rs.getInt("bus_id"), rs.getString("bus_name"),
                    rs.getString("driver_name"), rs.getString("from_city"),
                    rs.getString("to_city"), rs.getString("departure"),
                    rs.getString("duration"), rs.getInt("total_seats"),
                    rs.getDouble("fare"));
            }
        } catch (SQLException e) { System.err.println("[DB] getBusById: " + e.getMessage()); }
        return null;
    }
}
