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
public class Naloga06 extends Application
{
    @Override
    public void start(Stage stage)
    {
        Canvas canvas = new Canvas(900, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
    
        sierpinski(100, 500, 800, 500, 450, 100, gc);
    
        Pane root = new Pane(canvas);
        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Fraktal");
        stage.setScene(scene);
        stage.show();
        }
    
    public void sierpinski(int x1, int y1, int x2, int y2, int x3, int y3, GraphicsContext g)
        {
            int dx1,dx2,dx3,dy1,dy2,dy3;
            
            g.strokeLine(x1, y1, x2, y2);
            g.strokeLine(x1, y1, x3, y3);
            g.strokeLine(x2,y2,x3,y3);
            
            if(Math.hypot(x2 - x1, y2 - y1)>5){
                dx1 = (int) (x3+x1)/2;
                dy1 = (int) (y3+y1)/2;
                dx2 = (int) (x2+x3)/2;
                dy2 = (int) (y2+y3)/2;
                dx3 = (int) (x2+x1)/2;
                dy3 = (int) (y2+y1)/2;
                
                sierpinski(x1,y1, dx3,dy3, dx1, dy1, g);
                sierpinski(dx1,dy1, dx2,dy2, x3, y3, g);
                sierpinski(dx3,dy3, x2,y2, dx2,dy2, g);
                sierpinski(dx1,dy1, dx2,dy2, dx3,dy3, g);
            }
            else
                return;
            
        }
    
}