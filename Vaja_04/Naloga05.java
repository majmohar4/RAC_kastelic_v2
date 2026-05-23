import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.util.LinkedList;

public class Naloga05 extends Application {
    public record RTocka(int x, int y, Color barva) {}
    enum Smer {GOR, DESNO, DOL, LEVO}

    LinkedList<RTocka> ll = new LinkedList<>();
    Smer smer = Smer.DESNO;
    Pane root;

    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage stage) {
        napolni();
        root = new Pane();
        HBox buttons = new HBox(10);
        buttons.setLayoutY(300);
        Button cwButton = new Button("CW");
        Button ccwButton = new Button("CCW");
        Button napButton = new Button("NAP");

        buttons.getChildren().addAll(cwButton, ccwButton, napButton);
        root.getChildren().add(buttons);

        narisi();
        cwButton.setOnAction(e -> CwClicked());
        ccwButton.setOnAction(e->CcwClicked());
        napButton.setOnAction(e ->NapClicked());

        Scene scene = new Scene(root, 400, 400);
        stage.setScene(scene);
        stage.setTitle("igrca");
        stage.show();
    }

    public void napolni() {
        int x = 5, y = 6;
        for (int i = 0; i < 5; i++) {
            ll.add(new RTocka(x - i, y, Color.YELLOW));
        }
    }
    public void narisi() {
        root.getChildren().removeIf(n -> n instanceof Circle);
        for (RTocka t : ll) {
            Circle c = new Circle(t.x * 20, t.y * 20, 10, t.barva);
            root.getChildren().add(c);
        }
    }
    public void CwClicked() {
        smer = switch (smer) {
            case GOR -> Smer.DESNO;
            case DESNO -> Smer.DOL;
            case DOL -> Smer.LEVO;
            case LEVO -> Smer.GOR;
        };
        nap();
    }
    public void CcwClicked() {
        smer = switch (smer) {
            case GOR -> Smer.LEVO;
            case LEVO -> Smer.DOL;
            case DOL -> Smer.DESNO;
            case DESNO -> Smer.GOR;
        };
        nap();
    }
    public void NapClicked() {
        nap();
    }
    public void nap() {
        RTocka glava = ll.getFirst();
        int nx = glava.x;
        int ny = glava.y;
        switch (smer) {
            case GOR -> ny--;
            case DOL -> ny++;
            case DESNO -> nx++;
            case LEVO -> nx--;
        }
        ll.addFirst(new RTocka(nx, ny, Color.YELLOW));
        ll.removeLast();
        narisi();
    }
}
