package Main;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ClientHandler implements Runnable {

    private Socket socket;
    private ObjectInputStream in;
    private ObjectOutputStream out;
    public static List<String> transferWindow = new ArrayList<>(); 
    public ClientHandler(Socket socket) throws IOException {
        this.socket = socket;
        this.out = new ObjectOutputStream(socket.getOutputStream());
        this.in = new ObjectInputStream(socket.getInputStream());
    }

    @Override
    public void run() {
        try {
            Object request;
            while ((request = in.readObject()) != null) {
                if (request instanceof String) {
                    String message = (String) request;
                    String[] parts = message.split(",");
                    if (parts.length < 1) {
                        out.writeObject("Invalid request received.");
                        continue;
                    }

                    String command = parts[0];
                    if (command.equals("WINDOW")) {
                        //String clubName=parts[1];
                        //StringBuilder sb = new StringBuilder();
                        List<Players> WindowPlayer=new ArrayList<>();
                        synchronized (transferWindow) {
                        if (!transferWindow.isEmpty()) {
                            for (String p : transferWindow) {
                                if (!Server1.ByPlayerName(p).isEmpty()) {
                                    WindowPlayer.add(Server1.ByPlayerName(p).get(0));
                                }
                            }
                            // sb.deleteCharAt(sb.length() - 1);  // Remove trailing comma
                            // out.writeObject(sb.toString());
                            out.writeObject(WindowPlayer);
                        } else {
                            out.writeObject(WindowPlayer);
                        }
                    }
                    } else if (command.equals("BUY") && parts.length >= 3) {
                        String playerName = parts[1];
                        String clubName = parts[2];
                        synchronized (transferWindow) {
                        if (transferWindow.contains(playerName)) {
                            transferWindow.remove(playerName);
                            //CricketPlayerDatabase.ChangeClub(playerName, clubName);
                            Server1.ChangeClub(playerName, clubName);
                            // System.out.println("Change hoise server e "+Server1.ByPlayerName(playerName).get(0).getClub());
                        } else {
                        }
                    }
                    } else if (command.equals("SELL") && parts.length >= 2) {
                        String playerName = parts[1];
                        synchronized (transferWindow) {
                        transferWindow.add(playerName);
                        }
                        //out.writeObject("Player " + playerName + " put up for sale.");
                    } 
                    else if(command.equals("GIVE")){
                        String club=parts[1];
                        List<Players> p=Server1.ByClub(club);
                        synchronized(out) {
                            out.writeObject(p);
                            out.flush();
                        }
                    }
                    else {
                        //out.writeObject("Invalid command format.");
                    }
                }
            }
        } catch (Exception e) {
            //e.printStackTrace();
        } finally {
            closeConnection();
        }
    }

    public void closeConnection() {
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}