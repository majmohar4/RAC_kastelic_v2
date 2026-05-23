import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.*;
import java.time.LocalDateTime;

public class Naloga04 extends Application {

    ListView<Poll> seznam = new ListView<Poll>();
    Label status = new Label("");
    public void start(Stage stage) {
        Button aktivirajBtn = new Button("Aktiviraj");
        aktivirajBtn.setMaxWidth(Double.MAX_VALUE);
        aktivirajBtn.setOnAction(e -> aktiviraj());

        Button deaktivirajBtn = new Button("Deaktiviraj");
        deaktivirajBtn.setMaxWidth(Double.MAX_VALUE);
        deaktivirajBtn.setOnAction(e -> deaktiviraj());
        nalozi();
        VBox root = new VBox(10, new Label("Izberi"), seznam, aktivirajBtn, deaktivirajBtn, status);
        root.setPadding(new Insets(10));

        stage.setTitle("Naloga 04");
        stage.setScene(new Scene(root, 400, 400));
        stage.show();
    }

    void nalozi() {
        ObservableList<Poll> list = FXCollections.observableArrayList();
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/glasovanja", "root", "");
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("select * from poll");
    
            while (rs.next()) {
                Long id = rs.getLong("id");
                String vprasanje = rs.getString("vprasanje");
                LocalDateTime openedAt = null;
                LocalDateTime closedAt = null;
                if (rs.getTimestamp("openedAt") != null) {
                    openedAt = rs.getTimestamp("openedAt").toLocalDateTime();
                }
                if (rs.getTimestamp("closedAt") != null) {
                    closedAt = rs.getTimestamp("closedAt").toLocalDateTime();
                }
                list.add(new Poll(id, vprasanje, openedAt, closedAt));
            }
    
            conn.close();
        } catch (Exception e) {
            status.setText("Error: " + e.getMessage());
        }
        seznam.setItems(list);
    }

    void aktiviraj() {
        Poll izbran = seznam.getSelectionModel().getSelectedItem();
        if (izbran == null) {
            status.setText("nobeden izbran");
            return;
        }
        LocalDateTime zdaj = LocalDateTime.now();
        LocalDateTime zapiranje = zdaj.plusDays(10);
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/glasovanja", "root", "");
            Statement st = conn.createStatement();
    
            st.executeUpdate("update poll set closedAt = NOW() where openedAt < NOW() and closedAt > NOW()");
            st.executeUpdate("update poll set openedAt = '" + zdaj + "', closedAt = '" + zapiranje + "' where id = " + izbran.getId());
    
            conn.close();
            status.setText("Aktiviran: " + izbran.getVprasanje());
    
        } catch (Exception e) {
            status.setText("Error: " + e.getMessage());
        }
    
        nalozi();
    }

    void deaktiviraj() {
        Poll izbran = seznam.getSelectionModel().getSelectedItem();
        if (izbran == null) {
            status.setText("Nobben izbran");
            return;
        }
    
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/glasovanja", "root", "");
            Statement st = conn.createStatement();
            st.executeUpdate("update poll set closedAt = '" + LocalDateTime.now() + "' where id = " + izbran.getId());
            conn.close();
            status.setText("deaktiviran: " + izbran.getVprasanje());
        } catch (Exception e) {
            status.setText("Napaka: " + e.getMessage());
        }
    
        nalozi();
    }

    public static void main(String[] args) {
        launch(args);
    }
}