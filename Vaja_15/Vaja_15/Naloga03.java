import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Callback;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Naloga03 extends Application {

    TableView<ObservableList<String>> table = new TableView<ObservableList<String>>();
    TextArea queryInput = new TextArea("select * from poll");
    Label status = new Label("");

    class VrednostCelice implements Callback<CellDataFeatures<ObservableList<String>, String>, ObservableValue<String>> {
        int i;
        VrednostCelice(int i) { 
            this.i = i; 
        }
        public ObservableValue<String> call(CellDataFeatures<ObservableList<String>, String> p) {
            ObservableList<String> v = p.getValue();
            return new SimpleStringProperty(v != null && i < v.size() ? v.get(i) : "");
        }
    }

    public void start(Stage stage) {
        Button btn = new Button("Izvedi");
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setOnAction(e -> nalozi());
        queryInput.setPrefRowCount(3);
        StackPane tableContainer = new StackPane(table);
        VBox.setVgrow(tableContainer, Priority.ALWAYS);
        VBox root = new VBox(10, queryInput, btn, status, tableContainer);
        root.setPadding(new Insets(5));
        nalozi();
        stage.setTitle("vizualizacija");
        stage.setScene(new Scene(root, 850, 500));
        stage.show();
    }

    void nalozi() {
        table.getColumns().clear();
        table.getItems().clear();
        status.setText("");

        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/glasovanja", "root", "");
            ResultSet rs = conn.createStatement().executeQuery(queryInput.getText().trim());
            ResultSetMetaData meta = rs.getMetaData();
            int n = meta.getColumnCount();

            TableColumn<ObservableList<String>, String> casi = new TableColumn<ObservableList<String>, String>("Časi");
            boolean ima = false;
            for (int i = 1; i <= n; i++) {
                String ime = meta.getColumnLabel(i);
                TableColumn<ObservableList<String>, String> col = new TableColumn<ObservableList<String>, String>(ime);
                col.setCellValueFactory(new VrednostCelice(i - 1));
                if (ime.equalsIgnoreCase("openedAt") || ime.equalsIgnoreCase("closedAt")) {
                    casi.getColumns().add(col);
                    ima = true;
                } else {
                    table.getColumns().add(col);
                }
            }

            if (ima) table.getColumns().add(casi);
            ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();
            while (rs.next()) {
                ObservableList<String> vrstica = FXCollections.observableArrayList();
                for (int i = 1; i <= n; i++) {
                    Timestamp cas = null;
                    try {
                        cas = rs.getTimestamp(i);
                    } catch (Exception ex) {}
                    if (cas != null) {
                        LocalDateTime datum = cas.toLocalDateTime();
                        String formated = datum.format(DateTimeFormatter.ofPattern("dd. MM. yyyy HH:mm"));
                        vrstica.add(formated);
                    } else {
                        Object vrednost = rs.getObject(i);
                        String besedilo = vrednost == null ? "NULL" : vrednost.toString();
                        vrstica.add(besedilo);
                    }
                }
                data.add(vrstica);
            }

            table.setItems(data);
            conn.close();

        } catch (SQLException e) {
            status.setText("Napaka: " + e.getMessage());
        }
    }

    public static void main(String[] args) { launch(args); }
}