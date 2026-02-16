import java.io.*;
import java.net.*;
interface chatServices {
   public  void sendMessage(String message) throws IOException;
}

public class Server_ChatApp implements chatServices {

    private Socket socket;
    private PrintWriter out;

    public Server_ChatApp(Socket socket) throws IOException {
        this.socket = socket;
        this.out = new PrintWriter(socket.getOutputStream(), true);
    }

    @Override
    public void sendMessage(String message) throws IOException {
        out.println(message);
    }

    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(5002)) {
            System.out.println("Server started. Waiting for client...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            Server_ChatApp server = new Server_ChatApp(socket);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            BufferedReader keyboard = new BufferedReader(
                    new InputStreamReader(System.in));

            String clientMessage, serverMessage;

            while (true) {

                // Read from client
                if ((clientMessage = in.readLine()) != null) {
                    System.out.println("Candidate: " + clientMessage);
                } else {
                    System.out.println("Client disconnected.");
                    break;
                }

                // Send to client
                System.out.print("Interviewer: ");
                serverMessage = keyboard.readLine();
                server.sendMessage(serverMessage);

                if (serverMessage.equalsIgnoreCase("exit")) {
                    System.out.println("Server exiting...");
                    break;
                }
            }

            socket.close();

        } catch (IOException e) {
            System.out.println("Connection error: " + e.getMessage());
        }
    }
}
