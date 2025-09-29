import java.net.*;
import java.io.*;

public class IPFinder {
    String IP_NUMBER;
    String host;
    BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

    public void findIP() {
        System.out.println("Enter host name : ");
        try {
            host = input.readLine();
            InetAddress address = InetAddress.getByName(host);
            IP_NUMBER = address.toString();
            setIP(IP_NUMBER);
        } catch (Exception ex) {
            System.err.println(ex);
        }
    }

    public void setIP(String IP_NUMBER) {
        this.IP_NUMBER = IP_NUMBER;
    }

    public String getIP() {
        return IP_NUMBER;
    }
}