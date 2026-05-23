import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import java.awt.*;


public class naloga05 extends Application
{
  
  private znak s1 = new znak();
  private znak s2 = new znak();
  private znak s3 = new znak();
  
  @Override
  public void start(Stage stage)
  {
    Button gor = new Button("gor");
    Button dol = new Button("dol");
    Button stop = new Button("stop");
    s3.setNasl(s2);
    s2.setNasl(s1);
    
    
    //set an action on the button using method reference
    gor.setOnAction( e -> {
      try {
        s3.up();
      } catch (MOverFlowException es) {
          s3.overflow();
      }
      s3.osvezi();
    });
    dol.setOnAction( e -> {
          try {
            s3.down();
          } catch (MUnderFlowException ex) {
            s3.underflow();
          }
          s3.osvezi();
        });
    
        
    GridPane pane2 = new GridPane();
    pane2.add(s1, 0, 0);
    pane2.add(s2, 1, 0);
    pane2.add(s3, 2, 0);
    pane2.add(gor, 0, 1);
    pane2.add(dol, 1, 1);
    s1.set(0);
    s2.set(0);
    s3.set(0);
    
    // JavaFX must have a Scene (window content) inside a Stage (window)
    Scene scene = new Scene(pane2, 300,200);
    stage.setTitle("7-segmentni števec");
    stage.setScene(scene);
    
    // Show the Stage (window)
    stage.show();
  }
  
  private void buttonClick(ActionEvent event)
  {
  }
  class znak extends Pane {
    // instance variables - replace the example below with your own
    private int stanje;
    private Line a, b, c, d, e, f, g;
    
    znak nasl, pred;
    
    /**
     * Constructor for objects of class Segment
     */
    public znak()
    {
        stanje=0; nasl=null; pred=null;
        setPrefSize(80, 120);
        a = new Line(10, 10, 70, 10);
        b = new Line(70, 10, 70, 60);
        c = new Line(70, 60, 70, 110);
        d = new Line(10, 110, 70, 110);
        e = new Line(10, 60, 10, 110);
        f = new Line(10, 10, 10, 60);
        g = new Line(10, 60, 70, 60);
        getChildren().addAll(a, b, c, d, e, f, g);
    }
    
    public znak(znak pred){
        stanje=0; nasl=null; this.pred=pred;
    }
    
    public int getStanje(){
        return stanje;
    }
    
    
    public void overflow(){
      
          stanje=0;
      
          try {
              nasl.up();
            } catch ( NullPointerException e){
              
            } catch ( MOverFlowException e ){
                System.out.println(e);
                nasl.overflow();
            }
    }
    public void underflow() {
          try {
              down();
            } catch ( NullPointerException e){
              
            } catch ( MUnderFlowException e ){
                if(nasl==null){
                    stanje=9;
                    return;
                }
                System.out.println(e);
                stanje=9;
                nasl.underflow();
            }
    }
    
    public void up() throws MOverFlowException {
        stanje++;
        if (stanje>9)
          throw new MOverFlowException();
    }
    public void down() throws MUnderFlowException {
        stanje--;
        if(stanje<0)
            throw new MUnderFlowException();
    }
    
    
    public void setNasl(znak nasl){
        this.nasl = nasl;
    }
    
    public void setPrev(znak pred){
        this.pred=pred;
    }
    public void set(int s){
      stanje = s;
      stevka();
    }
    
    
    public String toString(){
        return ""+stanje;
    }
    public void osvezi(){
      stevka();
      if(nasl!=null)
        nasl.osvezi();
    }
    
    
    public void stevka(){
      boolean[][] stevke = {
        {true, true, true, true, true, true, false},     // 0
        {false, true, true, false, false, false, false}, // 1
        {true, true, false, true, true, false, true},    // 2
        {true, true, true, true, false, false, true},    // 3
        {false, true, true, false, false, true, true},   // 4
        {true, false, true, true, false, true, true},    // 5
        {true, false, true, true, true, true, true},     // 6
        {true, true, true, false, false, false, false},  // 7
        {true, true, true, true, true, true, true},      // 8
        {true, true, true, true, false, true, true}      // 9
      };
      Line[] segments = {a, b, c, d, e, f, g};
      for (int i = 0; i < 7; i++) {
        segments[i].setStrokeWidth(8);
        segments[i].setStroke(stevke[stanje][i] ? Color.RED : Color.LIGHTGRAY);
      }
    }
  }
}
