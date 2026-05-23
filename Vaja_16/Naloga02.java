import java.lang.*;
import java.util.*;
import javafx.application.Application;
import javafx.animation.PauseTransition;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
* Opis: 
* 
* @author maj
* @version 8. 3. 26
*/

public class Naloga02 extends Application {
	
	int glavni;
	WebView[] wviews = new WebView[6];
	VBox desni;
	StackPane levi;
	
	static String dir = "file:///Users/maj/Documents/Documents_synced/Vaje_kastelic_202526/Vaja_16/";
	static String[] urls = { "slika1.jpeg", "slika2.jpeg", "slika3.jpeg", "slika4.jpeg", "slika5.jpeg", "slika6.jpeg" };
	
	public static void main(String[] args){ 
		launch(args); 
	}
	
	@Override
	public void start(Stage stage) throws Exception{
		for(int i = 0; i < urls.length; i++){
			wviews[i] = new WebView();
			wviews[i].getEngine().load(dir+urls[i]);
			wviews[i].setPrefSize(300, 300 * 9 / 16);
			wviews[i].setMaxSize(300, 300 * 9 / 16);
		}
		glavni = 0;
		levi = new StackPane();
		setMain(glavni);
		desni = new VBox(4);
		desni.setPrefWidth(300);
		desni.setMaxWidth(300);
		for(int i = 1; i < urls.length; i++)
			dodajVDesni(i);
		stage.setScene(new Scene(new HBox(levi, desni), 1200, 700));
		stage.setTitle("Naloga2");
		stage.show();
		preklop();
	}
	
	void setMain(int x){
		wviews[x].setPrefSize(900, 700);
		wviews[x].setMaxSize(900, 700);
		levi.getChildren().setAll(wviews[x]);
		glavni = x;
	}
	
	void dodajVDesni(int x){
		wviews[x].setPrefSize(300, 300 * 9 / 16);
		wviews[x].setMaxSize(300, 300 * 9 / 16);
		var box = new VBox(wviews[x]);
		box.setUserData(x);
		box.setOnMouseClicked(e -> zamenjaj((VBox) e.getSource()));
		desni.getChildren().add(box);
	}
	
	void zamenjaj(VBox kamera){
		int novi = (int) kamera.getUserData();
		int stari = glavni;
		desni.getChildren().remove(kamera);
		setMain(novi);
		var box = new VBox(wviews[stari]);
		box.setUserData(stari); //shrani absolutni index v vboxc
		box.setOnMouseClicked(e ->zamenjaj((VBox) e.getSource()));
		wviews[stari].setPrefSize(300, 300 * 9 / 16);
		wviews[stari].setMaxSize(300, 300 * 9 / 16);
		desni.getChildren().add(0, box);
	}
	
	void preklop(){
		var p = new PauseTransition(Duration.seconds(10));
		p.setOnFinished(e -> {
			if(!desni.getChildren().isEmpty())
				zamenjaj((VBox) desni.getChildren().get(desni.getChildren().size()-1));
			preklop();
		});
		p.play();
	}
}