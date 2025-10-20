package MultiThreaded;

import java.io.*;
import java.net.*;

public class Client {

    public Runnable getRunnable() {
        return new Runnable() {
            @Override
            public void run() {
                int port = 8010;
                try {
            InetAddress address = InetAddress.getByName("localhost");
            try (Socket socket = new Socket(address, port);
                 PrintWriter toServer = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

                // Send message to server
                toServer.println("Hello from Client!");

                // Read response
                String line = fromServer.readLine();
                System.out.println("Response from Server: " + line);
            }
        } catch (IOException e) {
            System.out.println("Client exception: " + e.getMessage());
            e.printStackTrace();
        }
            }
        };
    }

    public static void main(String[] args) {
        Client client = new Client();
        for (int i = 0; i < 100; i++) {
            try {
                Thread thread = new Thread(client.getRunnable());
                thread.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
