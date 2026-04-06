import java.io.*;
import java.net.*;

public class DownloadWebpage {
    public static void main(String[] args) {
        try {
            // 1. Connect to server
            Socket socket = new Socket("www.google.com", 80);

            // 2. Send HTTP request
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println("GET / HTTP/1.1");
            out.println("Host: www.google.com");
            out.println("Connection: close");
            out.println(); // kết thúc header request

            // 3. Read response
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            // 4. Save to file
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("output.html")
            );

            String line;

            // 5. Bỏ HTTP header
            while ((line = in.readLine()) != null) {
                if (line.isEmpty()) {
                    break; // gặp dòng trống → hết header
                }
            }

            // 6. Ghi phần BODY (HTML)
            while ((line = in.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }

            writer.close();
            in.close();
            socket.close();

            System.out.println("Downloaded successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}