import java.lang.*;
import java.util.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

/**
* Opis: 
* 
* @author maj
* @version 8. 3. 26
*/
public class Naloga01 extends Application {
	
	public static void main(String[] args){ 
		launch(args); 
	}
	@Override
	public void start(Stage stage) throws Exception{
		var wv = new WebView();
		wv.getEngine().load("https://ekm.vegova.si");
		stage.setScene(new Scene(wv, 1200, 700));
		stage.show();
	}
}
