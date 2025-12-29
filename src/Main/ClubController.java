package Main;

import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

public class ClubController {
	
	@FXML
	private TextField clubField;
	
	@FXML
	private MenuButton menuButton;
	
	@FXML
	private MenuItem maxSalary;
	
	@FXML
	private MenuItem maxAge;
	
	@FXML
	private MenuItem maxHeight;
	
	@FXML
	private MenuItem totalYearlySalary;
	
	// club salary table
	@FXML
	private TableView<clubSalary> yearlySalaryField;
	
	@FXML
	private TableColumn<clubSalary, String> clubColumn;
	
	@FXML
	private TableColumn<clubSalary, Long> yearlySalaryColumn;
	
	
	// players table
	@FXML
	private TableView<Players> tableView;
	
	@FXML
	private TableColumn<Players, String> nameColumn;
	
	@FXML
	private TableColumn<Players, String> countryColumn;
	
	@FXML
	private TableColumn<Players, Integer> ageColumn;
	
	@FXML
	private TableColumn<Players, Integer> heightColumn;
	
	@FXML
	private TableColumn<Players, Integer> salaryColumn;
	
	@FXML
	private TableColumn<Players, String> positionColumn;
	
	@FXML
	private TableColumn<Players, Integer> numberColumn;
	
	private CricketPlayerDatabase app;
	
	@FXML
	public void initialize() {
		tableView.setVisible(false); // Hides the table
		tableView.setManaged(false); // Excludes the table from layout calculations
		
		// Is actually table
		yearlySalaryField.setVisible(false);
		yearlySalaryField.setManaged(false);
		
		
		// Configure player table
		nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
		countryColumn.setCellValueFactory(new PropertyValueFactory<>("country"));
		ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
		heightColumn.setCellValueFactory(new PropertyValueFactory<>("height"));
		salaryColumn.setCellValueFactory(new PropertyValueFactory<>("salary"));
		positionColumn.setCellValueFactory(new PropertyValueFactory<>("position"));
		numberColumn.setCellValueFactory(new PropertyValueFactory<>("number"));
	    
		
		// Configure club salary table
		clubColumn.setCellValueFactory(new PropertyValueFactory<>("clubName"));
		yearlySalaryColumn.setCellValueFactory(new PropertyValueFactory<>("yearlySalary"));
	}
	
	@FXML
    private void handleMenuItemAction(javafx.event.ActionEvent event) {
        MenuItem clickedItem = (MenuItem) event.getSource();
        menuButton.setText(clickedItem.getText()); // Update MenuButton's text to the clicked item's text
        
    }
	
	@FXML
	public void onSearch() {
		String option = menuButton.getText();
		
		String club = clubField.getText();
		
		if(club.isBlank()) return;
		
		tableView.getItems().clear();
		yearlySalaryField.getItems().clear();
		
		if(option == maxSalary.getText()) {
			tableView.setVisible(true); // Reveals the table
			tableView.setManaged(true);
			yearlySalaryField.setVisible(false);
			yearlySalaryField.setManaged(false);
			
			List<Players> p1 = CricketPlayerDatabase.MaxSalary(club);
			
			for(Players p : p1) {
				tableView.getItems().add(p);
			}
			
		}else if(option == maxAge.getText()) {
			tableView.setVisible(true); // Reveals the table
			tableView.setManaged(true);
			yearlySalaryField.setVisible(false);
			yearlySalaryField.setManaged(false);
			
			List<Players> p1 = CricketPlayerDatabase.MaxAge(club);
			
			for(Players p : p1) {
				tableView.getItems().add(p);
			}
			
		}else if(option == maxHeight.getText()) {
			tableView.setVisible(true); // Reveals the table
			tableView.setManaged(true);
			yearlySalaryField.setVisible(false);
			yearlySalaryField.setManaged(false);
			List<Players> p1 = CricketPlayerDatabase.MaxHeight(club);
			
			for(Players p : p1) {
				tableView.getItems().add(p);
			}
		}else if(option == totalYearlySalary.getText()) {
			tableView.setVisible(false); // Hides the table
			tableView.setManaged(false);
			yearlySalaryField.setVisible(true); // Reveals text
			yearlySalaryField.setManaged(true);
			
			Long totalSalary = CricketPlayerDatabase.TotalYearlySalary(club);
			yearlySalaryField.getItems().add(new clubSalary(club, totalSalary));
			
		}
	}
	
	public static class clubSalary{
		private String clubName;
		private Long yearlySalary;
		
		clubSalary(String clubName, Long yearlySalary){
			this.clubName = clubName;
			this.yearlySalary = yearlySalary;
		}
		
		public String getClubName() {
			return clubName;
		}
		
		public Long getYearlySalary() {
			return yearlySalary;
		}
		
	}
	
	public void setMainApp(CricketPlayerDatabase mainApp) {
		this.app = mainApp;
	}
}
