package Main;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

public class loginCon {

    Client c;

    private String club;
    private CricketPlayerDatabase main;

    private HashMap<String,String> password;

    private ScheduledExecutorService scheduler;


    // @FXML
    // private Button LoadButton;


    @FXML
    private TextField TextPass;

    @FXML
    private Label LabelPass;


    @FXML
    private Button BuyButton;

    @FXML
    private Button refresh;
    @FXML
    private TextField BuyPlayer;

    @FXML
    private TextField PlayerName;

    @FXML
    private Text PlayerSellText;

    @FXML
    private Button Refresh;

    @FXML
    private Label labelSell; 
    // @FXML
    // private Button ReloadButton;
    @FXML
    private Button RefreshBuy;
    @FXML
    private Text BuyText;
    @FXML
    private Label playerNBuy;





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





    @FXML
    private Button SellButton;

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



    @FXML
    private TextField ClubName;
    @FXML
    private TabPane tabplane;
    @FXML
    private Button loginButton;

    @FXML
    private Label txt1;
    @FXML
    private Text infofield;
    @FXML
    public void initialize() {
        // Configure table columns
        // tableView.setVisible(false);
		// tableView.setManaged(false);
        tabplane.setVisible(false);
		tabplane.setManaged(false);
        Refresh.setVisible(false);
        Refresh.setManaged(false);
        PlayerSellText.setVisible(false);
        PlayerSellText.setManaged(false);
        BuyText.setVisible(false);
        BuyText.setManaged(false);
        RefreshBuy.setVisible(false);
        RefreshBuy.setManaged(false);
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
        countryColumn.setCellValueFactory(new PropertyValueFactory<>("country"));
        clubColumn.setCellValueFactory(new PropertyValueFactory<>("club"));
        heightColumn.setCellValueFactory(new PropertyValueFactory<>("height"));
        salaryColumn.setCellValueFactory(new PropertyValueFactory<>("salary"));
        positionColumn.setCellValueFactory(new PropertyValueFactory<>("position"));
        numberColumn.setCellValueFactory(new PropertyValueFactory<>("number"));



        nameColumn1.setCellValueFactory(new PropertyValueFactory<>("name"));
        ageColumn1.setCellValueFactory(new PropertyValueFactory<>("age"));
        countryColumn1.setCellValueFactory(new PropertyValueFactory<>("country"));
        clubColumn1.setCellValueFactory(new PropertyValueFactory<>("club"));
        heightColumn1.setCellValueFactory(new PropertyValueFactory<>("height"));
        salaryColumn1.setCellValueFactory(new PropertyValueFactory<>("salary"));
        positionColumn1.setCellValueFactory(new PropertyValueFactory<>("position"));
        numberColumn1.setCellValueFactory(new PropertyValueFactory<>("number"));


        password=CricketPlayerDatabase.makePassword();

        scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(this::updateClubData, 0, 3, TimeUnit.SECONDS); 
    }


    private void updateClubData() {
        Platform.runLater(() -> {
            try {
                c.closeConnection();
                c=new Client("192.168.0.104", 12345);
                loadClub(club);
                loadTranferWindow(club);   
            } catch (Exception e) {
            }
        });
    }

    @FXML
    void OnSell(ActionEvent event)
    {
        SellButton.setVisible(false);
        SellButton.setManaged(false);
        Refresh.setVisible(true);
        Refresh.setManaged(true);
        PlayerName.setVisible(false);
        PlayerName.setManaged(false);
        labelSell.setVisible(false);
        labelSell.setManaged(false);
        PlayerSellText.setVisible(true);
        PlayerSellText.setManaged(true);
        String PlayerN=PlayerName.getText();


        //List<Players> p3=CricketPlayerDatabase.ByClub(club);
        c.sendPlayer(club);
        List<Players> p3=c.receivePlayers();


        boolean exists=false;
        for(Players p1 :p3) {
            if(p1.getName().equalsIgnoreCase(PlayerN))
            exists=true;
        }
        if(!exists)
        {
            PlayerSellText.setText("Player Not In My Club");
            return;
        }
        c.sendWindowRequest(club);
        try {
            List<Players> transferWindow=c.receiveData();
            for(Players p:transferWindow)
            {
                if(p.getName().equalsIgnoreCase(PlayerN))
                {
                    PlayerSellText.setText("Player already on Sale");
                    return;
                }
            }
        }catch(Exception e)
        {

        }
        c.sendSellPlayerRequest(PlayerN);
        PlayerSellText.setText("Player Up For Sell Succesfully.");
    }
    @FXML
    void OnBUY(ActionEvent event)
    {
        playerNBuy.setVisible(false);
        playerNBuy.setManaged(false);
        BuyButton.setVisible(false);
        BuyButton.setManaged(false);
        BuyPlayer.setVisible(false);
        BuyPlayer.setManaged(false);
        BuyText.setVisible(true);
        BuyText.setManaged(true);
        RefreshBuy.setVisible(true);
        RefreshBuy.setManaged(true);
        String PlayerN=BuyPlayer.getText();
        c.sendWindowRequest(club);
        try {
            List<Players> transferWindow=c.receiveData();
            for(Players p:transferWindow)
            {
                if(p.getName().equalsIgnoreCase(PlayerN) && !p.getClub().equalsIgnoreCase(club))
                {
                    c.sendBuyPlayerRequest(PlayerN, club);
                    c.closeConnection();
                    OnLogin();      //          ---------------------------------------------------------------------------
                    //loadClub(club);//---------------------------------------------------
                    //loadTranferWindow(club);//------------------------------------------------------------
                    BuyText.setText(PlayerN+" Is Succesfully Bought By "+ club);
                    return;
                }
            }
        }catch(Exception e)
        {
    
        }
        BuyText.setText("Player Not Up For Sell");
    }
    // @FXML
    // void OnReload()
    // {
    //     loadClub(club);
    // }
    @FXML
    void OnLogin() {
        infofield.setText(null);
        String club=ClubName.getText();
        String passwordC=TextPass.getText();
        for (Map.Entry<String, String> entry : password.entrySet()) {
            if(entry.getKey().equals(club))
            {
                if(entry.getValue().equals(passwordC))
                {
                    break;
                }
                else{
                    infofield.setText("Wrong Password");            
                    return;
                }
            }
        }
        try {
            c=new Client("192.168.0.104", 12345);
        } catch (IOException e) {
            e.printStackTrace();
        }
        if(club.isBlank())
        {
            infofield.setText("Club cannot be empty");
            return;
        }
        boolean clubIspresent=CricketPlayerDatabase.clubExist(club);
        if(clubIspresent)
        {
            this.club=club;
            loadClub(club);
            loadTranferWindow(club);
        }
        else
        {
            infofield.setText("No Club with such name");            
            return;
        }
        loginButton.setVisible(false);
        loginButton.setManaged(false);
        ClubName.setVisible(false);
        ClubName.setManaged(false);
        txt1.setVisible(false);
        txt1.setManaged(false);
        TextPass.setVisible(false);
        TextPass.setManaged(false);
        LabelPass.setManaged(false);
        LabelPass.setManaged(false);
        tabplane.setVisible(true);
		tabplane.setManaged(true);
    }
    public void loadClub(String club)
    {
        tableView.getItems().clear();
        c.sendPlayer(club);
        List<Players> p=c.receiveData();//---------------------------------------------------------------------------------
        for(Players p1 :p) {
            tableView.getItems().add(p1);
        }
    }
    public void loadTranferWindow(String club)
    {
        c.sendWindowRequest(club);
        try {
            tableView1.getItems().clear();
            List<Players> transferWindow=c.receiveData();
            for(Players p1 :transferWindow) {
                if(!p1.getClub().equalsIgnoreCase(club))
                tableView1.getItems().add(p1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    public void setMainApp(CricketPlayerDatabase mainApp) {
        main=mainApp;
    }
    @FXML
    void OnRefresh()
    {
        SellButton.setVisible(true);
        SellButton.setManaged(true);
        Refresh.setVisible(false);
        Refresh.setManaged(false);
        PlayerName.setVisible(true);
        PlayerName.setManaged(true);
        labelSell.setVisible(true);
        labelSell.setManaged(true);
        PlayerSellText.setVisible(false);
        PlayerSellText.setManaged(false);
        PlayerName.clear();
    }
    //@FXML
    // void OnLoad()
    // {
    //     //loadTranferWindow(club);//---------------------------------------------------------------
    //     OnLogin();
    // }

    @FXML
    void OnRefresh2()
    {
        BuyText.setVisible(false);
        BuyText.setManaged(false);
        RefreshBuy.setVisible(false);
        RefreshBuy.setManaged(false);
        playerNBuy.setVisible(true);
        playerNBuy.setManaged(true);
        BuyButton.setVisible(true);
        BuyButton.setManaged(true);
        BuyPlayer.setVisible(true);
        BuyPlayer.setManaged(true);
        BuyPlayer.clear();
    }
}
