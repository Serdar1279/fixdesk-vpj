package bg.uevarna.vpj.fixdesk;

import java.awt.EventQueue;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class FixDesk {

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            Connect db;
            try {
                db = new Connect();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Няма връзка с базата: \n" + ex.getMessage(), "Грешка при стартиране", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Runtime.getRuntime().addShutdownHook(new Thread(() -> db.close()));
            new MainFrame(db).setVisible(true);
        }
        );
    }
}
