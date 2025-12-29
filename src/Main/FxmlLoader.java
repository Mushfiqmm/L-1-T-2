package Main;

import java.net.URL;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;



// Not using and isn't necessary right now.
public class FxmlLoader {
	private Pane view;
	
	public Pane getPage(String fileName) {
		try {
			URL fileURL = CricketPlayerDatabase.class.getResource("/Main/"+fileName+".fxml");
			
			if(fileURL == null) {
				throw new java.io.FileNotFoundException("FXML file can't be found"); 
			}
			
			view = FXMLLoader.load(fileURL);
		}catch(Exception e) {
			System.out.println(e.getMessage());
			System.out.println("No page "+ fileName + " please check FXMLLoader.");
		}
		return view;
	}
}
