import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.shape.Line;
import javafx.stage.Stage;
import javax.sound.sampled.*;

public class Vaja05 extends Application {

    @Override
    public void start(Stage stage) {
        Group g = new Group();

        narisiDrevo(g, 500.0, 500.0, 500.0, 200.0);
        
        

        Scene scene = new Scene(g, 900, 600);
        stage.setTitle("šara");
        stage.setScene(scene);
        stage.show();
    }


    public void narisiDrevo(Group g, double x1, double y1, double x2, double y2){
        if((y1-y2) / Math.sin(Math.PI / 6) < 5)return;
        
        Line line = new Line();
        line.setStartX(x1);
        line.setStartY(y1);
        line.setEndX(x2);
        line.setEndY(y2);
        
        g.getChildren().add(line);
        
        y1= y1-(y1 - y2)/3;
        x1= x1+(x2 - x1)/3;
        x2 = x2-25;
        narisiDrevo(g, x1, y1, x2, y2);
        }

    public static void main(String[] args) {
        launch(args);
    }
}
