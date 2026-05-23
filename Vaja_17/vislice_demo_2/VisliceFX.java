import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.Group;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.*;
import java.sql.*;

public class VisliceFX extends Application {

    public static class BesedaModel {
        private SimpleIntegerProperty id;
        private SimpleStringProperty geslo;
        private SimpleIntegerProperty stUporab;
        private SimpleIntegerProperty uspesniPoskusi;

        public BesedaModel(int id, String geslo, int stUporab, int uspesniPoskusi) {
            this.id = new SimpleIntegerProperty(id);
            this.geslo = new SimpleStringProperty(geslo);
            this.stUporab = new SimpleIntegerProperty(stUporab);
            this.uspesniPoskusi = new SimpleIntegerProperty(uspesniPoskusi);
        }

        public int getId() { return id.get(); }
        public String getGeslo() { return geslo.get(); }
        public int getStUporab() { return stUporab.get(); }
        public int getUspesniPoskusi() { return uspesniPoskusi.get(); }
    }
    String geslo = "";
    String trenutno = "";
    int poskusi = 10;
    boolean igra = false;

    Label besedaLabel = new Label("Beseda: ");
    Label statusLabel = new Label("");
    Label poskusiLabel = new Label("Poskusi: 10");
    HBox gumbiBox = new HBox(5);
    TableView tabela = new TableView();

    @Override
    public void start(Stage stage) {
        TableColumn colId = new TableColumn("ID");
        colId.setCellValueFactory(new PropertyValueFactory("id"));

        TableColumn colGeslo = new TableColumn("Geslo");
        colGeslo.setCellValueFactory(new PropertyValueFactory("geslo"));

        TableColumn colSt = new TableColumn("St. uporab");
        colSt.setCellValueFactory(new PropertyValueFactory("stUporab"));

        TableColumn colUp = new TableColumn("Uspesni");
        colUp.setCellValueFactory(new PropertyValueFactory("uspesniPoskusi"));

        tabela.getColumns().addAll(colId, colGeslo, colSt, colUp);
        tabela.setPrefHeight(200);
        napolniTabelo();

        Label navodilo = new Label("Dolzina gesla:");
        TextField dolzinaField = new TextField();
        dolzinaField.setPrefWidth(50);
        Button zacniBtn = new Button("Zacni");

        zacniBtn.setOnAction(e -> {
            int n = Integer.parseInt(dolzinaField.getText().trim());
            zacniIgro(n);
        });

        HBox vnosBox = new HBox(10, navodilo, dolzinaField, zacniBtn);

        VBox root = new VBox(10, tabela, vnosBox, poskusiLabel, besedaLabel, gumbiBox, statusLabel);

        Scene scene = new Scene(root, 700, 500);

        scene.setOnKeyTyped(e -> {
            if (!igra) return;
            String vnos = e.getCharacter().toLowerCase();
            if (vnos.isEmpty()) return;
            char crka = vnos.charAt(0);
            if (crka < 'a' || crka > 'z') return;
            obdelajCrko(crka);
        });

        stage.setTitle("Vislice FX");
        stage.setScene(scene);
        stage.show();
    }

    void zacniIgro(int n) {
        VirBaza vir = new VirBaza();
        geslo = vir.getGeslo(n);
        if (geslo == null) {
            statusLabel.setText("Ni gesla te dolzine!");
            return;
        }
        geslo = geslo.toLowerCase();

        trenutno = "";
        for (int i = 0; i < geslo.length(); i++) {
            if (geslo.charAt(i) == ' ') { trenutno += " "; continue; }
            if (geslo.charAt(i) == geslo.charAt(0) || geslo.charAt(i) == geslo.charAt(geslo.length()-1))
                trenutno += geslo.charAt(i);
            else
                trenutno += "_";
        }

        poskusi = 10;
        igra = true;
        statusLabel.setText("Ugibaj!");
        posodobiGumbe();
    }

    void obdelajCrko(char crka) {
        if (geslo.indexOf(crka) >= 0) {
            String novo = "";
            for (int i = 0; i < geslo.length(); i++) {
                if (geslo.charAt(i) == crka) novo += crka;
                else novo += trenutno.charAt(i);
            }
            trenutno = novo;
        } else {
            poskusi--;
            statusLabel.setText("Napacno! Se " + poskusi + " poskusov.");
        }

        posodobiGumbe();

        if (trenutno.equals(geslo)) {
            statusLabel.setText("Zmaga! Geslo: " + geslo);
            igra = false;
            Vislice_4.posodobiStatistiko(geslo, true);
            napolniTabelo();
        } else if (poskusi <= 0) {
            statusLabel.setText("Konec! Geslo je bilo: " + geslo);
            igra = false;
            Vislice_4.posodobiStatistiko(geslo, false);
            napolniTabelo();
        }
    }

    void posodobiGumbe() {
        gumbiBox.getChildren().clear();
        poskusiLabel.setText("Poskusi: " + poskusi);
        besedaLabel.setText("Beseda: " + trenutno);
        for (int i = 0; i < trenutno.length(); i++) {
            Button btn = new Button(String.valueOf(trenutno.charAt(i)));
            btn.setPrefWidth(35);
            gumbiBox.getChildren().add(btn);
        }
    }

    void napolniTabelo() {
        ObservableList podatki = FXCollections.observableArrayList();
        try {
            Connection c = Vislice_4.getConn();
            ResultSet rs = c.createStatement().executeQuery(
                "SELECT id, geslo, st_uporab, uspesni_poskusi FROM besede");
            while (rs.next()) {
                podatki.add(new BesedaModel(
                    rs.getInt("id"),
                    rs.getString("geslo"),
                    rs.getInt("st_uporab"),
                    rs.getInt("uspesni_poskusi")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        tabela.setItems(podatki);
    }

    public static void main(String[] args) {
        launch(args);
    }
}