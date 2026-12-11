package bg.uevarna.vpj.fixdesk;

import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerRepository {

    private final Connection conn;

    public CustomerRepository(Connect db) {
        this.conn = db.getConnection();
    }

    public int count() throws SQLException {
        String query = "SELECT COUNT(*) AS count FROM customers";
        int count = 0;
        try (PreparedStatement stmt = conn.prepareStatement(query); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                count = rs.getInt("count");
            }
        }
        return count;
    }

    public List<Customer> loadAll() throws SQLException {
        String sql = """
                SELECT id, full_name, company, phone, email
                FROM customers
                ORDER BY full_name ASC
                """;
        List<Customer> result = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                result.add(readCustomer(rs));
            }
        }
        return result;
    }
    
    public List<Customer> search(String query) throws SQLException {
        String pattern = "%" + query.trim().toLowerCase() + "%";
        String sql = """
                SELECT id, full_name, company, phone, email
                FROM customers
                WHERE LOWER(full_name) LIKE ?
                   OR LOWER(COALESCE(company, '')) LIKE ?
                   OR LOWER(phone) LIKE ?
                   OR LOWER(COALESCE(email, '')) LIKE ?
                ORDER BY full_name ASC
                """;
        List<Customer> result = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            stmt.setString(3, pattern);
            stmt.setString(4, pattern);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    result.add(readCustomer(rs));
                }
            }
        }
        return result;
    }

    public int insert(Customer c) throws SQLException {
        String sql = """
                INSERT INTO customers (full_name, company, phone, email)
                VALUES (?, ?, ?, ?)
                """;
        int result = 0;
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, c.getFullName());
            stmt.setString(2, c.getCompany());
            stmt.setString(3, c.getPhone());
            stmt.setString(4, c.getEmail());
            result = stmt.executeUpdate();
        }
        return result;
    }
    
    public int update(Customer c) throws SQLException {
        String sql = """
                UPDATE customers
                SET full_name = ?, company = ?, phone = ?, email = ?
                WHERE id = ?
                """;
        int result = 0;
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, c.getFullName());
            stmt.setString(2, c.getCompany());
            stmt.setString(3, c.getPhone());
            stmt.setString(4, c.getEmail());
            stmt.setInt(5, c.getId());
            result = stmt.executeUpdate();
        }
        return result;
    }

    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM customers WHERE id = ?";
        int result = 0;
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            result = stmt.executeUpdate();
        }
        return result;
    }

    private Customer readCustomer(ResultSet rs) throws SQLException {
        return new Customer(
                rs.getInt("id"),
                rs.getString("full_name"),
                rs.getString("company"),
                rs.getString("phone"),
                rs.getString("email")
        );
    }
}
