package Main;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Client {
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;

    public Client(String host, int port) throws IOException {
        socket = new Socket(host, port);
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
    }

    public void sendWindowRequest(String club) {
        try {
            out.writeObject("WINDOW,"+club);
        } catch (IOException e) {
            e.printStackTrace();
        } 
    }

    public void sendBuyPlayerRequest(String playerName, String clubName){
        String request = "BUY," + playerName + "," + clubName;
        try {
            out.writeObject(request);
            //CricketPlayerDatabase.ChangeClub(playerName, clubName);
        } catch (IOException e) {
            e.printStackTrace();
        } 
        
    }

    public void sendSellPlayerRequest(String playerName) {
        String request = "SELL," + playerName;
        try {
            out.writeObject(request);
        } catch (IOException e) {
            e.printStackTrace();
        } 
        System.out.println("Sell request sent to the server");
    }
    public void sendClubPlayers(String club)
    {
        String request = "GIVE," + club;
        try {
            out.writeObject(request);
        } catch (IOException e) {
            e.printStackTrace();
        }  
        System.out.println("Sell request sent to the server");
    }
    public List<Players> receiveData() {
        //String allPlayer;
        List<Players> mainPlayers = new ArrayList<>();
        try {
        //     allPlayer = (String) in.readObject();
        //     System.err.println(allPlayer);

        // String[] player = allPlayer.split(",");
        // if (player.length != 0) {
        //     for (String p : player) {
        //         if (!CricketPlayerDatabase.ByPlayerName(p).isEmpty()) {
        //             mainPlayers.add(CricketPlayerDatabase.ByPlayerName(p).get(0));
        //         }
        //     }
        //}
        List<Players> Mp=(List<Players>) in.readObject();
        if(!Mp.isEmpty())
        mainPlayers=Mp;
        return mainPlayers;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return mainPlayers;
    }
    @SuppressWarnings("unchecked")
    public List<Players> receivePlayers() {
        List<Players> mm = new ArrayList<>();  
        try {
            mm = (List<Players>) in.readObject();
            
            // for(Players p1 :mm) {
            //     //tableView.getItems().add(p1);
            //     System.out.println(p1.getClub());
            // }
            // if (mm != null && !mm.isEmpty()) {
            //     System.out.println("First player received: " + mm.get(0));  
            // } else {
            //     System.out.println("No players or an empty list received.");  
            // }
            return mm;
        } catch (IOException e) {
            System.err.println("IOException occurred while receiving players: " + e.getMessage());
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            System.err.println("ClassNotFoundException occurred: " + e.getMessage());
            e.printStackTrace();
        }
        return mm; 
    }

    public void sendPlayer(String club) {
        String request = "GIVE," + club;
        try {
            out.writeObject(request);
        } catch (IOException e) {
            e.printStackTrace();
        } 
    }
    public void closeConnection() {
        try {
            if (out != null) {
                out.close();
            }
            if (in != null) {
                in.close();
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}