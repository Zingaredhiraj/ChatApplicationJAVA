
import java.io.*;
import java.net.*;
 interface chatServices {
public     void sendMessage(String message) throws IOException;
}

public class Client_ChatApp implements chatServices {

    private Socket socket;
    private PrintWriter out;

    public Client_ChatApp(Socket socket) throws IOException {
        this.socket = socket;
        this.out = new PrintWriter(socket.getOutputStream(), true);
    }

    @Override
    public void sendMessage(String message) throws IOException {
        out.println(message);
    }

    public static void main(String[] args) {

        try (Socket socket = new Socket("localhost", 5002)) {

            System.out.println("Connected to server.");

            Client_ChatApp client = new Client_ChatApp(socket);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            BufferedReader keyboard = new BufferedReader(
                    new InputStreamReader(System.in));

            String serverMessage, clientMessage;

            while (true) {

                // Send message to server
                System.out.print("Dhiraj : ");
                clientMessage = keyboard.readLine();
                client.sendMessage(clientMessage);

                if (clientMessage.equalsIgnoreCase("exit")) {
                    System.out.println("Client exiting...");
                    break;
                }

                // Read server reply
                if ((serverMessage = in.readLine()) != null) {
                    System.out.println("Interviwer: " + serverMessage);
                } else {
                    System.out.println("Server disconnected.");
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println("Unable to connect: " + e.getMessage());
        }
    }
}
