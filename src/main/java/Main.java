public class Main {
    public static void main(String[] args) {
        String IP_NUMBER = "127.0.0.1";

//        Alternatively, you can find your own IP address by using IPFinder class:
//        IPFinder ipFinder = new IPFinder();
//        ipFinder.findIP();
//        String IP_NUMBER = ipFinder.getIP();

        Client client = new Client();
        Server server = new Server();
        System.out.println("You can stop anytime by typing 'Over'");
        new Thread(() -> server.connectServer(1234)).start();
        new Thread(() -> client.connectClient(IP_NUMBER, 1234)).start();
    }
}
