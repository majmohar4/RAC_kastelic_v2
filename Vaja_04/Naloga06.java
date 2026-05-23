import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.util.LinkedList;

public class Naloga06 extends Application {
    class RTocka extends Circle{
        public int x,y;
        public RTocka(int x, int y, Color barva) {
            set(x, y, barva);
        }
        public void set(int x, int y, Color barva){
            this.x=x;
            this.y=y;
            setCenterX(x*20);
            setCenterY(y*20);
            setRadius(8);
            setFill(barva);
        }
    }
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
        int x = 10, y = 10;
        for (int i = 0; i < 5; i++) {
            ll.add(new RTocka(x - i, y, Color.YELLOW));
        }
        System.out.println(ll);
    }
    public void narisi() {
        root.getChildren().removeIf(n -> n instanceof Circle);
        for (RTocka t : ll) {
            root.getChildren().add(t);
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
        ll.addFirst(new RTocka(nx, ny, Color.YELLOW)); // nova glava
        ll.removeLast();
        narisi();
    }
}
    