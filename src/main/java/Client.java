import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public void connectClient(String IP_NUMBER, int port) {
        BufferedReader in;
        PrintWriter out;
        Socket socket;

        try {
            socket = new Socket(IP_NUMBER, port);
            in = new BufferedReader(new
                    InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(
                    socket.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);

            String input = "";
            while (!input.equalsIgnoreCase("Over")) {
                System.out.print("Enter message: ");
                input = sc.nextLine();
                out.println(input);

                String response = in.readLine();
                System.out.println(response);
            }
        } catch (IOException i) {
            System.out.println(i);
        }

        System.out.println("Server connection closed.");
    }
}
