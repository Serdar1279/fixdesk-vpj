package bg.uevarna.vpj.fixdesk;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Connect implements AutoCloseable {

    private static final String DEFAULT_URL = "jdbc:sqlite:fixdesk.db";
    private final Connection conn;

    public Connect() throws SQLException {
        this(DEFAULT_URL);
    }

    public Connect(String url) throws SQLException {
        this.conn = DriverManager.getConnection(url);
        initTables();
    }

    public Connection getConnection() {
        return conn;
    }

    private void initTables() throws SQLException {
        String sqlCustomers = """
                         CREATE TABLE IF NOT EXISTS customers (
                         id INTEGER PRIMARY KEY AUTOINCREMENT,
                         full_name TEXT NOT NULL,
                         company TEXT,
                         phone TEXT NOT NULL,
                         email TEXT
                         )
                         """;

        String sqlTickets = """
                           CREATE TABLE IF NOT EXISTS service_tickets (
                           id INTEGER PRIMARY KEY AUTOINCREMENT,
                           customer_id INTEGER NOT NULL,
                           device_type TEXT NOT NULL,
                           problem_desc TEXT NOT NULL,
                           status TEXT NOT NULL DEFAULT 'Приета',
                           price REAL NOT NULL DEFAULT 0.0,
                           FOREIGN KEY (customer_id) REFERENCES customers(id) ON DELETE CASCADE
                           )
                           """;

        try (Statement st = conn.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON;");
            st.execute(sqlCustomers);
            st.execute(sqlTickets);
        }
    }

    @Override
    public void close() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException ex) {
            System.err.print("Грешка при затваряне на връзката:" + ex.getMessage());
        }
    }

}
