package bg.uevarna.vpj.fixdesk;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServiceTicketRepository {

    private final Connection conn;

    public ServiceTicketRepository(Connect db) {
        this.conn = db.getConnection();
    }

    public int insert(ServiceTicket t) throws SQLException {
        String sql = "INSERT INTO service_tickets (customer_id, device_type, problem_desc, status, price) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, t.getCustomerId());
            ps.setString(2, t.getDevice());
            ps.setString(3, t.getIssue());
            ps.setString(4, t.getStatus());
            ps.setDouble(5, t.getPrice());
            return ps.executeUpdate();
        }
    }

    public List<ServiceTicket> loadByCustomerId(int customerId) throws SQLException {
        List<ServiceTicket> list = new ArrayList<>();
        String sql = "SELECT id, customer_id, device_type, problem_desc, status, price FROM service_tickets WHERE customer_id = ? ORDER BY id DESC";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new ServiceTicket(
                            rs.getInt("id"),
                            rs.getInt("customer_id"),
                            rs.getString("device_type"),
                            rs.getString("problem_desc"),
                            rs.getString("status"),
                            rs.getDouble("price")
                    ));
                }
            }
        }
        return list;
    }

    public List<ServiceTicket> loadAll() throws SQLException {
        List<ServiceTicket> list = new ArrayList<>();
        String sql = "SELECT id, customer_id, device_type, problem_desc, status, price FROM service_tickets ORDER BY id DESC";
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new ServiceTicket(
                        rs.getInt("id"),
                        rs.getInt("customer_id"),
                        rs.getString("device_type"),
                        rs.getString("problem_desc"),
                        rs.getString("status"),
                        rs.getDouble("price")
                ));
            }
        }
        return list;
    }

    public int update(ServiceTicket t) throws SQLException {
        String sql = "UPDATE service_tickets SET device_type = ?, problem_desc = ?, status = ?, price = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getDevice());
            ps.setString(2, t.getIssue());
            ps.setString(3, t.getStatus());
            ps.setDouble(4, t.getPrice());
            ps.setInt(5, t.getId());
            return ps.executeUpdate();
        }
    }

    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM service_tickets WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }
}
