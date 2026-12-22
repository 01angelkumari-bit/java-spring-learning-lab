
import java.io.*;
import java.net.*;

public class Client {

    Socket socket;
    BufferedReader br;
    PrintWriter out;

    // constructor
    public Client() {
        try {
            System.out.println("Sending request to server");

            socket = new Socket("127.0.0.1", 7777);

            System.out.println("connection done");

            br = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            out = new PrintWriter(socket.getOutputStream());

            startReading();
            startWriting();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= READING =================

    public void startReading() {

        Runnable r1 = () -> {

            System.out.println("reader started");

            try {

                while (true) {

                    String msg = br.readLine();

                    if (msg == null) {
                        closeConnection();
                        break;
                    }

                    if (msg.equals("exit")) {
                        System.out.println("Server terminated the chat");
                        closeConnection();
                        break;
                    }

                    System.out.println("Server: " + msg);
                }

            } catch (Exception e) {

                if (!socket.isClosed())
                    e.printStackTrace();
            }
        };

        new Thread(r1).start();
    }

    // ================= WRITING =================

    public void startWriting() {

        System.out.println("writer started...");

        Runnable r2 = () -> {

            try {

                BufferedReader br1 =
                        new BufferedReader(
                                new InputStreamReader(System.in));

                while (!socket.isClosed()) {

                    String content = br1.readLine();

                    out.println(content);
                    out.flush();

                    if (content.equals("exit")) {
                        System.out.println("You terminated the chat");
                        closeConnection();
                        break;
                    }
                }

            } catch (Exception e) {

                if (!socket.isClosed())
                    e.printStackTrace();
            }
        };

        new Thread(r2).start();
    }

    // ================= CLOSE EVERYTHING =================

    public void closeConnection() {

        try {

            br.close();
            out.close();
            socket.close();

            System.out.println("Read + Write + Socket closed");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        System.out.println("This is client side");

        new Client();
    }
}

