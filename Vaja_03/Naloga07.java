import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * Write a description of JavaFX class x here.
 *
 * @author maj
 * @version 19.10.2025
 */
public class Naloga07 extends Application
{
    @Override
    public void start(Stage stage)
    {
        Canvas canvas = new Canvas(900, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
    
        fraktal(new Tocka(500,500), 100, -90, gc);
    
        Pane root = new Pane(canvas);
        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Fraktal");
        stage.setScene(scene);
        stage.show();
        }
    
    public void fraktal(Tocka t, double dolzina, double kot, GraphicsContext g)
        {
            if(dolzina<5)
                return;
            
            double x2 = t.x+Math.cos(Math.toRadians(kot))*dolzina;
            double y2 = t.y+Math.sin(Math.toRadians(kot))*dolzina;
            
            g.strokeLine(t.x, t.y, x2, y2);
            
            Tocka m = new Tocka(x2,y2);
            fraktal(m, dolzina*0.75, kot+30,g);
            fraktal(m, dolzina*0.66, kot-50,g);
        }
    
}
class Tocka{
    double x;
    double y;
    public Tocka(double x, double y){
        this.x =x;
        this.y = y;
    }
}