package bg.uevarna.vpj.fixdesk.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:fixdesk.db";

    public static Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(DB_URL);
        try (Statement st = conn.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON;");
        }
        return conn;
    }

    public static void initDatabase() {
        String createCustomers = """
                CREATE TABLE IF NOT EXISTS customers (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    full_name TEXT NOT NULL,
                    company TEXT,
                    phone TEXT NOT NULL,
                    email TEXT
                );
                """;

        String createTickets = """
                CREATE TABLE IF NOT EXISTS service_tickets (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    customer_id INTEGER NOT NULL,
                    device_type TEXT NOT NULL,
                    brand_model TEXT NOT NULL,
                    serial_number TEXT NOT NULL,
                    issue_desc TEXT NOT NULL,
                    diagnostics TEXT,
                    status TEXT NOT NULL,
                    price REAL NOT NULL DEFAULT 0.0,
                    created_at TEXT NOT NULL,
                    FOREIGN KEY (customer_id) REFERENCES customers(id) ON DELETE CASCADE
                );
                """;

        try (Connection conn = getConnection();
             Statement st = conn.createStatement()) {
            st.execute(createCustomers);
            st.execute(createTickets);
            insertSampleDataIfEmpty(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void insertSampleDataIfEmpty(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM customers")) {
            if (rs.next() && rs.getInt(1) == 0) {
                st.executeUpdate("""
                        INSERT INTO customers (full_name, company, phone, email) VALUES
                        ('Георги Димитров', 'Алфа Принт ЕООД', '0888112233', 'g.dimitrov@alfaprint.bg'),
                        ('Елена Петрова', 'Балкан Логистика АД', '0887445566', 'e.petrova@balkanlog.bg'),
                        ('Иван Колев', 'Колев Консулт ООД', '0899778899', 'office@kolevconsult.bg');
                        """);
            }
        }

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM service_tickets")) {
            if (rs.next() && rs.getInt(1) == 0) {
                st.executeUpdate("""
                        INSERT INTO service_tickets (
                            customer_id, device_type, brand_model, serial_number,
                            issue_desc, diagnostics, status, price, created_at
                        ) VALUES
                        (1, 'Принтер', 'HP LaserJet Pro M404dn', 'VNB3R11204',
                         'Засяква листове и дава грешка 50.2', 'Износена фюзер секция', 'Чака част', 95.00, '2026-12-02'),
                        (2, 'Лаптоп', 'Lenovo ThinkPad T14 Gen 2', 'PF3A8812',
                         'Не се включва, не свети индикация при зареждане', 'Къс съединение на вход за захранване', 'Диагностика', 40.00, '2026-12-04'),
                        (3, 'Скенер', 'Canon imageFORMULA DR-C225W', 'CN994120',
                         'Подава по няколко листа наведнъж', 'Замърсени ролки за подаване', 'Готов', 30.00, '2026-12-05');
                        """);
            }
        }
    }
}