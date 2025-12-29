package Main;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class AddPlayerController {
	@FXML
	private TextField nameField;
	@FXML
	private TextField countryField;
	@FXML
	private TextField ageField;
	@FXML
	private TextField heightField;
	@FXML
	private TextField clubField;
	@FXML
	private TextField positionField;
	@FXML
	private TextField numberField;
	@FXML
	private TextField salaryField;
	
	@FXML
	private Label nameLabel;
	@FXML
	private Label countryLabel;
	@FXML
	private Label ageLabel;
	@FXML
	private Label heightLabel;
	@FXML
	private Label clubLabel;
	@FXML
	private Label positionLabel;
	@FXML
	private Label numberLabel;
	@FXML
	private Label salaryLabel;
	
	@FXML
	private Text infoField;
	
	@FXML
	private Button submitButton;
	@FXML
	private Button refreshButton;
	
	CricketPlayerDatabase app;

	public void setMainApp(CricketPlayerDatabase mainApp) {
		this.app = mainApp;
	}
	
	@FXML
	public void initialize() {
		infoField.setVisible(false);
		infoField.setManaged(false);
		
		refreshButton.setVisible(false);
		refreshButton.setManaged(false);
		
		// Submit options visible
		nameField.setVisible(true);
		nameField.setManaged(true);
		
		countryField.setVisible(true);
		countryField.setManaged(true);
		
		ageField.setVisible(true);
		ageField.setManaged(true);
		
		heightField.setVisible(true);
		heightField.setManaged(true);
		
		positionField.setVisible(true);
		positionField.setManaged(true);
		
		salaryField.setVisible(true);
		salaryField.setManaged(true);
		
		numberField.setVisible(true);
		numberField.setManaged(true);
		
		clubField.setVisible(true);
		clubField.setManaged(true);
		
		// labels
		
		nameLabel.setVisible(true);
		nameLabel.setManaged(true);
		
		countryLabel.setVisible(true);
		countryLabel.setManaged(true);
		
		ageLabel.setVisible(true);
		ageLabel.setManaged(true);
		
		heightLabel.setVisible(true);
		heightLabel.setManaged(true);
		
		positionLabel.setVisible(true);
		positionLabel.setManaged(true);
		
		salaryLabel.setVisible(true);
		salaryLabel.setManaged(true);
		
		numberLabel.setVisible(true);
		numberLabel.setManaged(true);
		
		clubLabel.setVisible(true);
		clubLabel.setManaged(true);
		
		submitButton.setVisible(true);
		submitButton.setManaged(true);
	}
	
	@FXML
	public void onSubmit() {
		
		// Refresh options visible
		infoField.setVisible(true);
		infoField.setManaged(true);
					
		refreshButton.setVisible(true);
		refreshButton.setManaged(true);
					
		// Submit options invisible
		nameField.setVisible(false);
		nameField.setManaged(false);
					
		countryField.setVisible(false);
		countryField.setManaged(false);
					
		ageField.setVisible(false);
		ageField.setManaged(false);
					
		heightField.setVisible(false);
		heightField.setManaged(false);
					
		positionField.setVisible(false);
		positionField.setManaged(false);
					
		salaryField.setVisible(false);
		salaryField.setManaged(false);
					
		numberField.setVisible(false);
		numberField.setManaged(false);
					
		clubField.setVisible(false);
		clubField.setManaged(false);
		
		
		nameLabel.setVisible(false);
		nameLabel.setManaged(false);
		
		countryLabel.setVisible(false);
		countryLabel.setManaged(false);
		
		ageLabel.setVisible(false);
		ageLabel.setManaged(false);
		
		heightLabel.setVisible(false);
		heightLabel.setManaged(false);
		
		positionLabel.setVisible(false);
		positionLabel.setManaged(false);
		
		salaryLabel.setVisible(false);
		salaryLabel.setManaged(false);
		
		numberLabel.setVisible(false);
		numberLabel.setManaged(false);
		
		clubLabel.setVisible(false);
		clubLabel.setManaged(false);
		
		submitButton.setVisible(false);
		submitButton.setManaged(false);
		
		try {
			String name = nameField.getText();
			String country = countryField.getText();
			Integer age = Integer.parseInt(ageField.getText());
			Double height = Double.parseDouble(heightField.getText());
			String club = clubField.getText();
			String position = positionField.getText();
			Integer number = Integer.parseInt(numberField.getText());
			Integer salary = Integer.parseInt(salaryField.getText());
			
			
			// Checking exceptions
			if(age < 0) {
				
				infoField.setText("Age can't be Negative!!");
				return;
			}else if(height < 0) {

				infoField.setText("Height can't be Negative!!");
				return;
			}else if(salary < 0) {

				infoField.setText("Salary can't be Negative!!");
				return;
			}else if(number < 0) {

				infoField.setText("Number can't be Negative!!");
				return;
			}
			
			List<Players> p1 = CricketPlayerDatabase.BySalary(1999999999, 0);
			
			for(Players p : p1) {
				if(p.getName().equalsIgnoreCase(name))
	            {
					infoField.setText("Player name must be Unique!");
					return;
	            }
			}
			
			Players newPlayer = new Players(name, country, age, height, club, position, number, salary);
			
			infoField.setText("Player added Successfully");

			CricketPlayerDatabase.player.add(newPlayer);
			// Adding the player to the actual data base
			
			// try(FileWriter writer = new FileWriter("D:\\EclipseIDE\\workspace-directory\\MushfiqsProject\\src\\players.txt", true)){
			// 	writer.write(name + "," + country + "," + age + "," + height + "," + club + "," + position + "," + number + "," + salary + "\n");
			// }catch(Exception e) {
			// 	infoField.setText("An error occured while saving data. Couldn't save");
			// }
			
		}catch(Exception e) {
			infoField.setText("Empty/Invalid input");
			System.out.println("Empty input");
		}	
	}
	
	@FXML
	public void onRefresh() {
		initialize();
		
		nameField.clear();
		countryField.clear();
		clubField.clear();
		ageField.clear();
		heightField.clear();
		positionField.clear();
		numberField.clear();
		salaryField.clear();
	}
}
