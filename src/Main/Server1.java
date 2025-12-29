package Main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import javafx.concurrent.Service;
public class Server1 {
    private static final int PORT = 12345;
    private ServerSocket serverSocket;
    private List<ClientHandler> clients;
    public static List<Players> PlayerSource = new ArrayList<>();
    private static final String playerFile="C:\\Users\\Mushfiq\\Downloads\\2205028 (22)\\MushfiqsProject\\src\\players.txt";
    public Server1() {
        clients = new ArrayList<>();
    }
    
    public void start() throws IOException {
        serverSocket = new ServerSocket(PORT);
        System.out.println("Server is listening on port " + PORT);
        
        while (true) {
            Socket socket = serverSocket.accept();
            ClientHandler clientHandler = new ClientHandler(socket);
            clients.add(clientHandler);
            new Thread(clientHandler).start();
        }
    }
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
            PlayerSource.add(p);
        }
        br.close();
        }
        catch(IOException e)
        {
            System.out.println("error loading player data"+ e.getMessage());
            return;
        }
    }
    public static synchronized void ChangeClub(String players, String club) {
        for(Players p:PlayerSource)
        {
            if(p.getName().equals(players))
            {
                p.setClub(club);
                return;
            }
        }
    }
    public static synchronized List<Players> ByClub(String club)
    {
        List <Players> p1=new ArrayList<>();
        for(Players p:PlayerSource)
        {
            
                if(p.getClub().equalsIgnoreCase(club))
                {
                    p1.add(p);
                }
        }
        return p1;   
    }
    public static void main(String[] args) throws IOException {
        TakeFromFile();
        Server1 server = new Server1();
        server.start();
    }
   
    public static synchronized List<Players> ByPlayerName(String nam) {
        List <Players> p1=new ArrayList<>();
        for(Players p:PlayerSource)
        {
            if(p.getName().equalsIgnoreCase(nam))
            {
                p1.add(p);
                break;
            }
        }
        return p1;
    }
}
