import java.io.*;
import java.net.*;
import java.util.*;
import javax.swing.*;

public class ChatServer {
    private static Set<ClientHandler> clients = new HashSet<>();

    public static void main(String[] args) {
        int port = 1234;

        System.out.println("Server is running on port " + port);

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            while (true) {
                Socket socket = serverSocket.accept(); // chờ client
                System.out.println("New client connected");

                ClientHandler client = new ClientHandler(socket);
                clients.add(client);
                client.start(); // thread riêng cho mỗi client
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // gửi message cho tất cả client
    public static void broadcast(String message, ClientHandler sender) {
        for (ClientHandler client : clients) {
            if (client != sender) {
                client.sendMessage(message);
            }
        }
    }
}

// xử lý từng client
class ClientHandler extends Thread {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            out = new PrintWriter(socket.getOutputStream(), true);

            String message;

            while ((message = in.readLine()) != null) {
                System.out.println("Received: " + message);

                // gửi cho các client khác
                ChatServer.broadcast(message, this);
            }

        } catch (IOException e) {
            System.out.println("Client disconnected");
        }
    }

    public void sendMessage(String msg) {
        out.println(msg);
    }
}