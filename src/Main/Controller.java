package Main;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class Controller {

	@FXML
    private TextField nameField;
	
	@FXML
	private Button nameSubmit;
	
	@FXML
	private Text playerData;
	
	@FXML
	private TextField positionField;
	
	@FXML
	private TextField clubField;
	
	@FXML
	private TextField countryField;
	
	@FXML
	private TextField lowField;
	
	@FXML
	private TextField highField;
	
	// Table 1 Position
	@FXML
	private TableView<Players> tableView;
	@FXML
	private TableColumn<Players, String> nameColumn;
	@FXML
	private TableColumn<Players, String> countryColumn;
	@FXML
	private TableColumn<Players, String> clubColumn;
	@FXML
	private TableColumn<Players, Integer>  ageColumn;
	@FXML
	private TableColumn<Players, Double> heightColumn;
	@FXML
	private TableColumn<Players, Integer> salaryColumn;
	@FXML
	private TableColumn<Players, String> positionColumn;
	@FXML 
	private TableColumn<Players, Integer> numberColumn;
	
	
	// Table 2 Club and Country
	@FXML
	private TableView<Players> tableView1;
	@FXML
	private TableColumn<Players, String> nameColumn1;
	@FXML
	private TableColumn<Players, String> countryColumn1;
	@FXML
	private TableColumn<Players, String> clubColumn1;
	@FXML
	private TableColumn<Players, Integer>  ageColumn1;
	@FXML
	private TableColumn<Players, Double> heightColumn1;
	@FXML
	private TableColumn<Players, Integer> salaryColumn1;
	@FXML
	private TableColumn<Players, String> positionColumn1;
	@FXML 
	private TableColumn<Players, Integer> numberColumn1;
	
	// Table 2 Salary
	@FXML
	private TableView<Players> tableView2;
	@FXML
	private TableColumn<Players, String> nameColumn2;
	@FXML
	private TableColumn<Players, String> countryColumn2;
	@FXML
	private TableColumn<Players, String> clubColumn2;
	@FXML
	private TableColumn<Players, Integer>  ageColumn2;
	@FXML
	private TableColumn<Players, Double> heightColumn2;
	@FXML
	private TableColumn<Players, Integer> salaryColumn2;
	@FXML
	private TableColumn<Players, String> positionColumn2;
	@FXML 
	private TableColumn<Players, Integer> numberColumn2;
	
	// Table 3 Country Wise Player Count
	@FXML
	private TableView<KeyValue> tableView3;
	@FXML
	private TableColumn<KeyValue, String> countryColumn3;
	@FXML
	private TableColumn<KeyValue, Integer> playerCountColumn3;
	
	
	private CricketPlayerDatabase app;
	
	@FXML
    public void initialize() {
        // Configure table columns
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
        countryColumn.setCellValueFactory(new PropertyValueFactory<>("country"));
        clubColumn.setCellValueFactory(new PropertyValueFactory<>("club"));
        heightColumn.setCellValueFactory(new PropertyValueFactory<>("height"));
        salaryColumn.setCellValueFactory(new PropertyValueFactory<>("salary"));
        positionColumn.setCellValueFactory(new PropertyValueFactory<>("position"));
        numberColumn.setCellValueFactory(new PropertyValueFactory<>("number"));
        
        
        // Configure table1 columns
        nameColumn1.setCellValueFactory(new PropertyValueFactory<>("name"));
        ageColumn1.setCellValueFactory(new PropertyValueFactory<>("age"));
        countryColumn1.setCellValueFactory(new PropertyValueFactory<>("country"));
        clubColumn1.setCellValueFactory(new PropertyValueFactory<>("club"));
        heightColumn1.setCellValueFactory(new PropertyValueFactory<>("height"));
        salaryColumn1.setCellValueFactory(new PropertyValueFactory<>("salary"));
        positionColumn1.setCellValueFactory(new PropertyValueFactory<>("position"));
        numberColumn1.setCellValueFactory(new PropertyValueFactory<>("number"));
        
     // Configure table2 columns
        nameColumn2.setCellValueFactory(new PropertyValueFactory<>("name"));
        ageColumn2.setCellValueFactory(new PropertyValueFactory<>("age"));
        countryColumn2.setCellValueFactory(new PropertyValueFactory<>("country"));
        clubColumn2.setCellValueFactory(new PropertyValueFactory<>("club"));
        heightColumn2.setCellValueFactory(new PropertyValueFactory<>("height"));
        salaryColumn2.setCellValueFactory(new PropertyValueFactory<>("salary"));
        positionColumn2.setCellValueFactory(new PropertyValueFactory<>("position"));
        numberColumn2.setCellValueFactory(new PropertyValueFactory<>("number"));
        
        // Configure Table 3 Columns
        countryColumn3.setCellValueFactory(new PropertyValueFactory<>("key"));
        playerCountColumn3.setCellValueFactory(new PropertyValueFactory<>("value"));
    }
	
    @FXML
    public void nameSearchSubmit(ActionEvent e) {
        // Set an event handler for the TextField
        String name = nameField.getText();
//        System.out.println("Name entered: " + name);
        if(name.isBlank()) return;
        
        List<Players> p1=CricketPlayerDatabase.ByPlayerName(name);
        if(p1.isEmpty())
        {
//            System.out.println("No such player with this name");
        	playerData.setText("No such player with this name");
        }
        else
        {
            for(Players p:p1)
            {
//                System.out.println(p);
//            	playerData.setText(p.toString());
            	String text = "Name    : "+p.getName()+"\nCountry : "+p.getCountry()+"\nClub    : "+p.getClub()+"\nAge     : "+p.getAge()+"\nHeight  : "+p.getHeight()+"\nSalary  : "+p.getSalary()+"\nPosition: "+p.getPosition()+"\nNumber  : "+p.getNumber();
            	playerData.setText(text);
            }
        }
        
    } 
    @FXML
    public void positionSearchSubmit(ActionEvent e) {
    	String position = positionField.getText();
    	
    	// Emptying the table before adding new elements
    	tableView.getItems().clear();
    	
    	if(position.isBlank()) return;   	
    	
    	List<Players> p1= CricketPlayerDatabase.ByPosition(position);
    	if(p1.isEmpty()) {
    		
    	}else {
    		for(Players p : p1) {
    			tableView.getItems().add(p);
    		}
    	}
    }
    
    @FXML
    public void clubAndCountrySearchSubmit() {
    	String club = clubField.getText();
    	String country = countryField.getText();
    	
    	// Emptying the table before adding new elements
    	tableView1.getItems().clear();
    	
    	if(club.isBlank() || country.isBlank()) return;
    	
    	List<Players> p1 = CricketPlayerDatabase.BYClubAndCountry(country, club);
    	if(p1.isEmpty()) {
    		
    	}else {
    		for(Players p :p1) {
    			tableView1.getItems().add(p);
    		}
    	}
    }
    
    public void salarySearchSubmit() {
    	Integer low, high;
    	try {
    		low = Integer.parseInt(lowField.getText());
        	high = Integer.parseInt(highField.getText());
    	}catch(Exception e) {
    		System.out.println("Exception");
    		return;
    	}
    	tableView2.getItems().clear();
    	
    	List<Players> p1 = CricketPlayerDatabase.BySalary(high, low);
    	if(p1.isEmpty()) {
//    		System.out.println("Players not Found.");
    	}else {
    		
//    		System.out.println("Players Found.");
    		for(Players p :p1) {
    			tableView2.getItems().add(p);
    		}
    	}
    }
    
    // Bridge Class to connect HashMap to tableView
    public class KeyValue {
        private final SimpleStringProperty key;
        private final SimpleIntegerProperty value;

        public KeyValue(String key, int value) {
            this.key = new SimpleStringProperty(key);
            this.value = new SimpleIntegerProperty(value);
        }

        public String getKey() {
            return key.get();
        }

        public SimpleStringProperty keyProperty() {
            return key;
        }

        public int getValue() {
            return value.get();
        }

        public SimpleIntegerProperty valueProperty() {
            return value;
        }
    }

    
    public void countryWisePlayerCountTab() {
    	
    	tableView3.getItems().clear();
    	
    	HashMap<String, Integer> map  = CricketPlayerDatabase.ByCountryWisePlayerCount();
    	ObservableList<KeyValue> data = FXCollections.observableArrayList();
    	
    	for(Map.Entry<String, Integer> entry : map.entrySet()) {
    		data.add(new KeyValue(entry.getKey(), entry.getValue()));
    	}
    	tableView3.setItems(data);
    }
    
    public void setMainApp(CricketPlayerDatabase mainApp) {
        this.app = mainApp;
    }
}
