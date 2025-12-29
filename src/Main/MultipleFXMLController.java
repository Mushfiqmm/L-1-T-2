package Main;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

public class MultipleFXMLController implements Initializable {

	@FXML
	private Label label;
	
	@FXML
	private BorderPane mainPane;
	
	@FXML
	Button button1;
	@FXML
	Button button2;
	@FXML
	Button button3;
	@FXML
	Button button4;
	@FXML 
	Button button5;
	CricketPlayerDatabase mainApp;
	
	@FXML
	private void handleButton1Action(ActionEvent event) {
		System.out.println("Clicked Button 1");
//		FxmlLoader object = new FxmlLoader(); // Not requiring
//		Pane view = object.getPage("searchPlayer.fxml"); // Not requiring
		
		
		Pane view = null;
		// load the page
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("searchPlayer.fxml"));
	    
	    try {
	        // Load the view and get the controller
	        view = loader.load();
	        Controller screen1Controller = loader.getController();
	        
	        // Pass the reference of MainApp (this) to the controller of screen1
	        screen1Controller.setMainApp(mainApp);  // Assuming your MainApp is the current class
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
		mainPane.setCenter(view);
	}
	
	
	@FXML
	private void handleButton2Action(ActionEvent event) {
		System.out.println("Clicked Button 2");
//		FxmlLoader object = new FxmlLoader(); // Not requiring
//		Pane view = object.getPage("searchPlayer.fxml"); // Not requiring
		
		
		Pane view = null;
		// load the page
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("searchClub.fxml"));
	    
	    try {
	        // Load the view and get the controller
	        view = loader.load();
	        ClubController screen2Controller = loader.getController();
	        
	        // Pass the reference of MainApp (this) to the controller of screen1
	        screen2Controller.setMainApp(mainApp);  // Assuming your MainApp is the current class
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
		mainPane.setCenter(view);
	}
	
	@FXML
	private void handleButton3Action(ActionEvent event) {
		System.out.println("Clicked Button 3");
//		FxmlLoader object = new FxmlLoader(); // Not requiring
//		Pane view = object.getPage("searchPlayer.fxml"); // Not requiring
		
		
		Pane view = null;
		// load the page
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("addPlayer.fxml"));
	    try {
	        // Load the view and get the controller
	        view = loader.load();
	        AddPlayerController screen3Controller = loader.getController();
	        
	        // Pass the reference of MainApp (this) to the controller of screen1
	        screen3Controller.setMainApp(mainApp);  // Assuming your MainApp is the current class
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
		mainPane.setCenter(view);
	}
	
	@FXML
	private void handleButton4Action(ActionEvent event) {
		System.out.println("Clicked Button 4");
		CricketPlayerDatabase.savePlayer();
		Platform.exit();
	}
	
	public void setMainApp(CricketPlayerDatabase app) {
		this.mainApp = app;
	}
	@FXML
	private void handleButton5Action(ActionEvent event){
		System.out.println("Clicked Button 5");
		
		
		Pane view = null;
		// load the page
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("login.fxml"));
	    
	    try {
	        // Load the view and get the controller
	        view = loader.load();
	        loginCon screen3Controller = loader.getController();
	        
	        // Pass the reference of MainApp (this) to the controller of screen1
	        screen3Controller.setMainApp(mainApp);  // Assuming your MainApp is the current class
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
		mainPane.setCenter(view);
	}
	
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		// TODO Auto-generated method stub
		 // Clear focus from all buttons
	    button1.setFocusTraversable(false);
	    button2.setFocusTraversable(false);
	    button3.setFocusTraversable(false);
	    button4.setFocusTraversable(false);
		button5.setFocusTraversable(false);
	}

}
