import java.net.*;
import java.io.*;

public class Server {

    ServerSocket Server;
    Socket socket;
    BufferedReader br;       // for read op
    PrintWriter out;         // for write op

    // constructor
    public Server() {

        try {

            Server = new ServerSocket(7777);

            System.out.println("server ready to accept connection");
            System.out.println("waiting for connection");

            socket = Server.accept();

            // read and write streams
            br = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            out = new PrintWriter(socket.getOutputStream());

            startReading();
            startWriting();

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= READING =================

    public void startReading() {

        Runnable r1 = () -> {

            System.out.println("reader started");

            try {

                while (!socket.isClosed()) {

                    String msg = br.readLine();

                    // client disconnected
                    if (msg == null) {
                        closeConnection();
                        break;
                    }

                    // client typed exit
                    if (msg.equals("exit")) {

                        System.out.println(
                                "exited..client terminated the chat");

                        closeConnection();
                        break;
                    }

                    System.out.println("Client: " + msg);
                }

            }
            catch (Exception e) {

                if (!socket.isClosed()) {
                    e.printStackTrace();
                }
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

                    // server typed exit
                    if (content.equals("exit")) {

                        System.out.println(
                                "You terminated the chat");

                        closeConnection();
                        break;
                    }
                }

            }
            catch (Exception e) {

                if (!socket.isClosed()) {
                    e.printStackTrace();
                }
            }
        };

        new Thread(r2).start();
    }

    // ================= CLOSE EVERYTHING =================

    public void closeConnection() {

        try {

            br.close();          // READ closed
            out.close();         // WRITE closed
            socket.close();      // SOCKET closed
            Server.close();      // SERVER SOCKET closed

            System.out.println(
                    "Read + Write + Socket closed");

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        System.out.println("this is server");

        new Server();
    }
}

