import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.util.LinkedList;
import javafx.event.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.util.HashMap;
import javafx.scene.Node;

/**
* Opis: 
* 
* @author maj
* @version 5. 11. 25
*/
public class Naloga01 extends Application{

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		launch(args);
	}
	
	Kaca kaca = new Kaca();
	Pane root;
	HashMap<Tocka,String> map;
	
	@Override
	public void start(Stage stage) {
		root = new Pane();
		map = new HashMap<Tocka,String>();
		
		HBox buttons = new HBox(10);
		buttons.setLayoutY(300);
		Button desno = new Button("desno");
		Button levo = new Button("levo");
		Button naprej = new Button("naprej");
		
		
		kaca.jabolko();
		kaca.add(new Tocka(10, 10, new Smer()));
			root.getChildren().add(kaca.getFirst());
		
		desno.setOnAction(e->  { 
			kaca.desno(); 
			root.requestFocus();
		});
		levo.setOnAction(e ->  {
			kaca.levo(); 
			root.requestFocus();
		});
		naprej.setOnAction(e ->  {
			kaca.premakni();
			root.requestFocus();
		});
		buttons.getChildren().addAll(levo, desno, naprej);
		root.getChildren().add(buttons);
		
		
		Scene scene = new Scene(root, 400, 400);
		
		scene.setOnKeyPressed(keyListener);
		root.requestFocus();
		
		stage.setScene(scene);
		stage.setTitle("igrca");
		stage.show();
	}
	private EventHandler<KeyEvent> keyListener = new EventHandler<KeyEvent>() {
		@Override
		public void handle(KeyEvent event) {
			if(event.getCode() == KeyCode.UP || event.getCode() == KeyCode.DOWN ||
			event.getCode() == KeyCode.RIGHT || event.getCode() == KeyCode.LEFT) {
				kaca.premakni();
			} 
			else if(event.getCode() == KeyCode.SPACE) {
				//your code for shooting the missile
			}
			event.consume();
		}
	};
	class Kaca extends LinkedList<Tocka>{
		public void levo(){
			this.getFirst().s.levo();
			premakni();
			init();
		}
		public void desno(){
			this.getFirst().s.desno();
			premakni();
			init();
		}
		public void premakni(){
			var temp =this.getFirst().naslednji();
			this.addFirst(temp);
			//root.getChildren().add(this.getFirst());
			System.out.println(map.get(temp));
			if(map.containsKey(temp)){
				System.out.println("Jabolko pojeden!");
				root.getChildren().removeIf(n -> n instanceof Tocka && 
					((Tocka) n).getFill() == Color.RED &&
					((Tocka) n).x == temp.x &&
					((Tocka) n).y == temp.y);
				map.remove(temp); // jabolko odstranimo iz zemlje
				jabolko();
			} else {
				this.removeLast(); // kača ne raste
			}
			init();
		}
		public void init() {
			root.getChildren().removeIf(n -> (n instanceof Tocka) && ((Tocka)n).getFill() == Color.BLUE);
			for(Tocka t : this){
					if(!root.getChildren().contains(t)){
						root.getChildren().add(t);
					}
				}
		}
		public void jabolko(){
			var t=new Tocka((int)(Math.random()*10), (int)(Math.random()*10));
			map.put(t, "jabolko");
			root.getChildren().add(t);
			System.out.println(t);
		}
	}
	class Tocka extends Circle{
		public int x,y;
		public Smer s;
		public Tocka(int x, int y){
			set(x, y, Color.RED);
			s=new Smer();
		}
		public Tocka(int x, int y, Smer s) {
			set(x, y, Color.BLUE);
			this.s=s;
		}
		public void set(int x, int y, Color barva){
			this.x=x;
			this.y=y;
			setCenterX(x*20);
			setCenterY(y*20);
			setRadius(8);
			setFill(barva);
		}
		public Tocka naslednji(){
			return new Tocka(x+s.x, y+s.y, s);
		}
		@Override
		public boolean equals(Object obj) {
			if(this == obj) return true;
			if(obj == null || getClass() != obj.getClass()) return false;
			Tocka other = (Tocka) obj;
			return x == other.x && y == other.y;
		}
		public boolean equals(Tocka b){
			if(this.hashCode() == b.hashCode())
				return true;
			return false;
		}
		@Override
		public int hashCode() {
			int hash = 7;
			hash = 31 * hash + x;
			hash = 31 * hash + y;
			return hash;
		}
		@Override
		public String toString(){
			return ("T("+x+","+y+")");
		}
	}
}

class Smer extends SmerAbstract {
	public Smer() {
		x = 1;
		y = 0;
	}
	@Override
	public void levo() {
		int temp =x;
		x=-y;
		y=temp;
	}
	@Override
	public void desno() {
		int temp =x;
		x=y;
		y=-temp;
	}
}


abstract class SmerAbstract {
	
	protected int x,y; // smer
	public abstract void levo();
	public abstract void desno();
}

	