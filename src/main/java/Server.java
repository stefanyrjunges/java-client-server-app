import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public void connectServer(int port) {
        BufferedReader in = null;
        PrintWriter out = null;
        ServerSocket server = null;
        Socket s = null;

        try {
            server = new ServerSocket(port);
            System.out.println("Server started on port: " + port);
            s = server.accept();
            System.out.println("Client accepted.");

            in = new BufferedReader(new
                    InputStreamReader(s.getInputStream()));
            out = new PrintWriter(
                    s.getOutputStream(), true);
            System.out.println("Waiting message...");

            String input;
            while ((input = in.readLine()) != null && !input.equalsIgnoreCase("Over")) {
                System.out.println("Client says: " + input);
                out.println("Server received: " + input);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println("Closing resources...");
            try {
                if (in != null) in.close();
                if (out != null) out.close();
                if (s != null) s.close();
                if (server != null) server.close();
            } catch (IOException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
            System.out.println("Client connection closed.");
        }
    }
}
