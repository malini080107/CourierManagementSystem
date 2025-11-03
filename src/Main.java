import db.DBConnection;

public class Main {
    public static void main(String[] args) {
        DBConnection.getConnection();
        javax.swing.SwingUtilities.invokeLater(() -> new ui.MainMenu().setVisible(true));
    }
}
