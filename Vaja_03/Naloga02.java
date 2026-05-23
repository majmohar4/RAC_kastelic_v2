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
public class Naloga02 extends Application
{
    @Override
    public void start(Stage stage)
    {
        Canvas canvas = new Canvas(900, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
    
        drawFractal(100, 400, 500, 400, gc, 4);
    
        Pane root = new Pane(canvas);
        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Fraktal");
        stage.setScene(scene);
        stage.show();
        }
    
    public void drawFractal (int x1, int y1, int x5, int y5,
                                        GraphicsContext g, int stopnja)
        {
            int deltaX, deltaY, x2, y2, x3, y3, x4, y4;
            
            if ( stopnja==0 )
                g.strokeLine(x1, y1, x5, y5);
            else
            {
                deltaX = x5 - x1;  
                deltaY = y5 - y1;
                
                x2 = x1 + deltaX / 3;  
                y2 = y1 + deltaY / 3;  
                
                double SQ = java.lang.Math.sqrt(3.0) / 6;  // višina
                
                x3 = (int) ((x1+x5)/2 + SQ * (y1-y5));
                y3 = (int) ((y1+y5)/2 + SQ * (x5-x1));  
                
                x4 = x1 + deltaX * 2/3;  
                y4 = y1 + deltaY * 2/3;  
                
                drawFractal (x1, y1, x2, y2, g, stopnja-1);
                drawFractal (x2, y2, x3, y3, g, stopnja-1);
                drawFractal (x3, y3, x4, y4, g, stopnja-1);
                drawFractal (x4, y4, x5, y5, g, stopnja-1);
            }
        }
    
}