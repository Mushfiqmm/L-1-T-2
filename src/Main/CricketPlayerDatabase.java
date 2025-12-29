package Main;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.DoubleUnaryOperator;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class CricketPlayerDatabase extends Application{
    
	double x, y = 0;
	
	@Override
	public void start(Stage stage) throws IOException {
		
			FXMLLoader loader = new FXMLLoader(getClass().getResource("sample.fxml"));
			Parent root = loader.load();
			
			// Setting the main application
			MultipleFXMLController mainController = loader.getController();
			mainController.setMainApp(this);
			
			Scene sc = new Scene(root);
			stage.initStyle(StageStyle.UNDECORATED);
			stage.setScene(sc);
			stage.show();
			
		
			// To move the window around
			root.setOnMousePressed(evt ->{
				x = evt.getSceneX();
				y = evt.getSceneY();
			});
			
			root.setOnMouseDragged(evt->{
				stage.setX(evt.getScreenX() - x);
				stage.setY(evt.getScreenY() - y);
			});
		
    }

    public static void main(String[] args){
    	// Load player data
    	TakeFromFile();
        launch();
    }
	
	
	
    //public static Client c;
	public static List<Players> player=new ArrayList<>();
    private static Scanner scanner=new Scanner(System.in);
    private static final String playerFile="C:\\Users\\Mushfiq\\Downloads\\2205028 (22)\\MushfiqsProject\\src\\players.txt";
//    public static void main(String[] args) throws Exception
//    {
//        TakeFromFile();
//        mainmenu();
//    }
    
    public static void TakeFromFile()
    {
        String line;
        try(BufferedReader br=new BufferedReader(new FileReader(playerFile)))
        {
        while (true) {
            line = br.readLine();
            if (line == null) break; 
            String[] data=line.split(",");
            String name=data[0];
            String country=data[1];
            int age=Integer.parseInt(data[2]);
            double height=Double.parseDouble(data[3]);
            String club=data[4];
            String position=data[5];
            int number=data.length >6 && !data[6].isEmpty()? Integer.parseInt(data[6]) : 0;
            int weeklySalary= Integer.parseInt(data[data.length-1]);
            Players p =new Players(name,country,age,height,club,position,number,weeklySalary);
            player.add(p);
        }
        br.close();
        }
        catch(IOException e)
        {
            System.out.println("error loading player data"+ e.getMessage());
            return;
        }
    }
    public static void mainmenu()
    {
        System.out.println("Main Menu:\n");
        System.out.println("(1) Search players\n");
        System.out.println("(2) Search Clubs\n");
        System.out.println("(3) Add Player\n");
        System.out.println("(4) Exit System\n");
        System.out.println("Choose an option: \n");
        int option =scanner.nextInt();
        scanner.nextLine();
        while(option>4||option<1){
            System.out.println("Error invalid input\n");
            System.out.println("Main Menu:\n");
            System.out.println("(1) Search players\n");
            System.out.println("(2) Search Clubs\n");
            System.out.println("(3) Add Player\n");
            System.out.println("(4) Exit System\n");
            System.out.println("Choose an option: \n");
            option=scanner.nextInt();
            scanner.nextLine();
        }
        switch(option)
        {
            case 1:
                SearchPLayer();
                break;
            case 2:
                Searchclub();
                break;
            case 3:
                AddPlayer();
                break;
            case 4:
                savePlayer();
                System.out.println("Exiting");
                break;
            default:
                System.out.println("Invalid input");
        }
    }
    public static void SearchPLayer()
    {
        System.out.println("Player Searching Options:\n");
        System.out.println("(1) By Player Name\n");
        System.out.println("(2) By Club and Country\n");
        System.out.println("(3) By Position\n");
        System.out.println("(4) By Salary Range\n");
        System.out.println("(5) Country-wise player count\n");
        System.out.println("(6) Back to Main Menu\n");
        int option=scanner.nextInt();
        scanner.nextLine();
        while(option>6||option<1){
            System.out.println("Error invalid input\n");
            System.out.println("Player Searching Options:\n");
            System.out.println("(1) By Player Name\n");
            System.out.println("(2) By Club and Country\n");
            System.out.println("(3) By Position\n");
            System.out.println("(4) By Salary Range\n");
            System.out.println("(5) Country-wise player count\n");
            System.out.println("(6) Back to Main Menu\n");
            option=scanner.nextInt();
            scanner.nextLine();
        }
        switch(option)
        {
            case 1:
                System.out.println("Input a player name: ");
                String nam=scanner.nextLine();
                List<Players> p1=ByPlayerName(nam);
                if(p1.isEmpty())
                {
                    System.out.println("No such player with this name");
                }
                else
                {
                    for(Players p:p1)
                    {
                        System.out.println(p);
                    }
                }
                mainmenu();
                break;
            case 2:
                System.out.println("Input a country:");
                String country=scanner.nextLine();
                System.out.println("Input a club:");
                String club=scanner.nextLine();
                List<Players> p2=BYClubAndCountry(country,club);
                if(p2.isEmpty())
                {
                    System.out.println("No such player with this club and country");
                }
                else
                {
                    for(Players p:p2)
                    {
                        System.out.println(p);
                    }
                }
                mainmenu();
                break;
            case 3:
                System.out.println("Input position:");
                String position=scanner.nextLine();
                List<Players> p3=ByPosition(position);
                if(p3.isEmpty())
                {
                    System.out.println("No such player with this position");
                }
                else
                {
                    for(Players p:p3)
                    {
                        System.out.println(p);
                    }
                }
                mainmenu();
                break;
            case 4:
                System.out.println("Input two number as a range for weekly Salary:");
                System.out.println("Give upper limit:");
                int high=scanner.nextInt();
                scanner.nextLine();
                System.out.println("Give lower limit:");
                int low=scanner.nextInt();
                scanner.nextLine();
                List<Players> p4=BySalary(high,low);
                if(p4.isEmpty())
                {
                    System.out.println("No such player with this weeklySalary range");
                }
                else
                {
                    for(Players p:p4)
                    {
                        System.out.println(p);
                    }
                }
                mainmenu();
                //System.out.println("Exiting");
                break;
            case 5:
                HashMap<String,Integer> map=ByCountryWisePlayerCount();
                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    System.out.println(entry.getKey() + ": " + entry.getValue()+"\n");
                }
                mainmenu();
                break;
            case 6:
                mainmenu();
                break;
            default:
                System.out.println("Invalid input");
        }
    }
    public static void Searchclub()
    {
        System.out.println("Club Searching Options:\n");
        System.out.println("(1) Player(s) with the maximum salary of a club\n");
        System.out.println("(2) Player(s) with the maximum age of a club\n");
        System.out.println("(3) Player(s) with the maximum height of a club\n");
        System.out.println("(4) Total yearly salary of a club\n");
        System.out.println("(5) Back to Main Menu\n");
        int option=scanner.nextInt();
        scanner.nextLine();
        while(option>5||option<1){
            System.out.println("Error invalid input\n");
            System.out.println("Club Searching Options:\n");
            System.out.println("(1) Player(s) with the maximum salary of a club\n");
            System.out.println("(2) Player(s) with the maximum age of a club\n");
            System.out.println("(3) Player(s) with the maximum height of a club\n");
            System.out.println("(4) Total yearly salary of a club\n");
            System.out.println("(5) Back to Main Menu\n");
            option=scanner.nextInt();
            scanner.nextLine();
        }
        switch(option)
        {
            case 1:
                System.out.println("Input club name: ");
                String club=scanner.nextLine();
                List<Players> p1=MaxSalary(club);
                if(p1.isEmpty())
                {
                    System.out.println("No such club with this name");
                }
                else
                {
                    for(Players p:p1)
                    {
                        System.out.println(p);
                    }
                }
                mainmenu();
                break;
            case 2:
                System.out.println("Input club name: ");
                String club1=scanner.nextLine();
                List<Players> p2=MaxAge(club1);
                if(p2.isEmpty())
                {
                    System.out.println("No such club with this name");
                }
                else
                {
                    for(Players p:p2)
                    {
                        System.out.println(p);
                    }
                }
                mainmenu();
                break;
            case 3:
                System.out.println("Input club name: ");
                String club2=scanner.nextLine();
                List<Players> p3=MaxHeight(club2);
                if(p3.isEmpty())
                {
                    System.out.println("No such club with this name");
                }
                else
                {
                    for(Players p:p3)
                    {
                        System.out.println(p);
                    }
                }
                mainmenu();
                break;
            case 4:
                System.out.println("Input club name: ");
                String club3=scanner.nextLine();
                Long ts=TotalYearlySalary(club3);
                if(ts!=0)
                {
                    System.out.println(ts);
                }
                else
                System.out.println("No such club with this name");
                mainmenu();
                break;
            case 5:
                mainmenu();
                break;
            default:
                System.out.println("Invalid input");
        }
    }
    public static void AddPlayer()
    {
        System.out.println("Enter player details: ");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        for(Players p1:player)
        {
            if(p1.getName().equalsIgnoreCase(name))
            {
                System.out.println("Player with this name already exists");
                return;
            }
        }
        System.out.print("Country: ");
        String country = scanner.nextLine();
        System.out.print("Age: ");
        int age = scanner.nextInt();
        while(age<0)
        {
            System.out.println("Age cannot be negative.Give Age again: ");
            age = scanner.nextInt();
        }
        System.out.print("Height: ");
        double height = scanner.nextDouble();
        while(height<0)
        {
            System.out.println("Heigth cannot be negative.Give height again: ");
            height = scanner.nextDouble();
        }
        scanner.nextLine();
        System.out.print("Club: ");
        String club = scanner.nextLine();
        System.out.print("Position: ");
        String position = scanner.nextLine();
        System.out.print("Jersey number (enter -1 to skip jersey number):");
        int number = scanner.nextInt();
        while(number<0 && number!=-1)
        {
            System.out.println("Jersey Number cannot be negative.Give Jersey number(enter -1 to skip) again: ");
            number = scanner.nextInt();
        }
        System.out.print("Weekly Salary: ");
        int salary = scanner.nextInt();
        while(salary<0)
        {
            System.out.println("Weekly Salary cannot be negative.Give Weekly Salary again: ");
            salary = scanner.nextInt();
        }
        Players newPlayer = new Players(name, country, age, height, club, position, number, salary);
        // if (addPlayer(newPlayer)) {
        //     System.out.println("Player added successfully!");
        // } else {
        //     System.out.println("Player with this name already exists");
        // }
        player.add(newPlayer);
        System.out.println("Player added successfully!");
        mainmenu();
    }
    // public static boolean addPlayer(Players p)
    // {
    //     for(Players p1:player)
    //     {
    //         if(p1.getName().equalsIgnoreCase(p.getName()))
    //         {
    //             return false;
    //         }
    //     }
    //     player.add(p);
    //     return true;
    // }
    public static void savePlayer()
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(playerFile))) {
            for (Players p : player) {
                writer.write(p.getName() + "," + p.getCountry() + "," + p.getAge() + "," + p.getHeight() + "," + p.getClub() + "," + p.getPosition() + "," + p.getNumber() + "," + p.getSalary());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving player data: " + e.getMessage());
        }
    }
    public static List<Players> MaxSalary(String club)
    {
        int max=Integer.MIN_VALUE;
        List <Players> p1=new ArrayList<>();
        for(int i=0;i<player.size();i++)
        {
            if(player.get(i).getClub().equalsIgnoreCase(club))
            {
                if(player.get(i).getSalary()>max)
                {
                    max=player.get(i).getSalary();
                    p1.clear();
                    p1.add(player.get(i));
                }
                else if(player.get(i).getSalary()==max)
                {
                    p1.add(player.get(i));
                }
            }
        }
        return p1;
    }
    public static List<Players> MaxAge(String club)
    {
        int max=Integer.MIN_VALUE;
        List <Players> p1=new ArrayList<>();
        for(int i=0;i<player.size();i++)
        {
            if(player.get(i).getClub().equalsIgnoreCase(club))
            {
                if(player.get(i).getAge()>max)
                {
                    max=player.get(i).getAge();
                    p1.clear();
                    p1.add(player.get(i));
                }
                else if(player.get(i).getAge()==max)
                {
                    p1.add(player.get(i));
                }
            }
        }
        return p1;
    }
    public static List<Players> MaxHeight(String club)
    {
        double max=Double.MIN_VALUE;
        List <Players> p1=new ArrayList<>();
        for(int i=0;i<player.size();i++)
        {
            if(player.get(i).getClub().equalsIgnoreCase(club))
            {
                if(player.get(i).getHeight()>max)
                {
                    max=player.get(i).getHeight();
                    p1.clear();
                    p1.add(player.get(i));
                }
                else if(player.get(i).getHeight()==max)
                {
                    p1.add(player.get(i));
                }
            }
        }
        return p1;
    }
    public static Long TotalYearlySalary(String club)
    {
        Long max=0L;
        for(int i=0;i<player.size();i++)
        {
            if(player.get(i).getClub().equalsIgnoreCase(club))
            {
                max+=player.get(i).getSalary();
            }
        }
        return max*52;
    }
    public static List<Players> ByPlayerName(String nam)
    {
        //System.err.println(nam);
        List <Players> p1=new ArrayList<>();
        for(Players p:player)
        {
            if(p.getName().equalsIgnoreCase(nam))
            {
                p1.add(p);
                break;
            }
        }
        return p1;
    }
    public static List<Players> BYClubAndCountry(String country,String club)
    {
        List <Players> p1=new ArrayList<>();
        for(Players p:player)
        {
            if(p.getCountry().equalsIgnoreCase(country))
            {
                if(p.getClub().equalsIgnoreCase(club)||club.equals("ANY"))
                {
                    p1.add(p);
                }
            }
        }
        return p1;    
    }
    public static List<Players> ByClub(String club)
    {
        List <Players> p1=new ArrayList<>();
        for(Players p:player)
        {
            
                if(p.getClub().equalsIgnoreCase(club))
                {
                    p1.add(p);
                }
        }
        return p1;   
    }
    public static List<Players> ByPosition(String position)
    {
        List <Players> p1=new ArrayList<>();
        for(Players p:player)
        {
            if(p.getPosition().equalsIgnoreCase(position))
            {
                p1.add(p);
            }
        }
        return p1;
    }
    public static HashMap<String,Integer> ByCountryWisePlayerCount()
    {
        List<String> unique=new ArrayList<>();
        HashMap<String,Integer> map=new HashMap<>();
        for(Players p:player)
        {
            if(!containsIgnoreCase(unique,p.getCountry()))
            {
                    unique.add(p.getCountry());
                    int count=0;
                    for(Players q:player)
                    {
                        if(p.getCountry().equalsIgnoreCase(q.getCountry()))
                        {
                            count++;
                        }
                    }
                    // System.out.println(p.getCountry()+": "+count);
                    map.put(p.getCountry(),count);
            }
        }
        return map;
    }
    public static boolean containsIgnoreCase(List<String> list, String str) {
        for (String item : list) {
            if (item.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
    public static boolean clubExist(String club)
    {
        for(Players p:player)
        {
            if(club.equals(p.getClub()))
            {
                return true;
            }
        }
        return false;
    }
    public static List<Players> BySalary(int high,int low)
    {
        List<Players> p1=new ArrayList<>();
        for(Players p:player)
        {
            if(p.getSalary()>low && p.getSalary()<high)
            {
                p1.add(p);
            }
        }
        return p1;
    }

    public static void ChangeClub(String players, String club) {
        for(Players p:player)
        {
            if(p.getName().equals(players))
            {
                p.setClub(club);
                return;
            }
        }
    }

    public static HashMap<String,String> makePassword() {
        List<String> unique=new ArrayList<>();
        HashMap<String,String> map=new HashMap<>();
        for(Players p:player)
        {
            if(!containsIgnoreCase(unique,p.getClub()))
            {
                    unique.add(p.getClub());
                    Long count=0L;
                    for(Players q:player)
                    {
                        if(p.getClub().equalsIgnoreCase(q.getClub()))
                        {
                            count+=q.getSalary();
                        }
                    }
                    count*=52;
                    // System.out.println(p.getCountry()+": "+count);
                    map.put(p.getClub(),String.valueOf(count));
            }
        }
        return map;
    }
}