import java.io.DataInputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(2003);
        System.out.println("Server started. Waiting for client...");

        Socket socket = serverSocket.accept();
        System.out.println("Client connected.");

        DataInputStream in = new DataInputStream(socket.getInputStream());
        String msg = in.readUTF();

        if (msg.equalsIgnoreCase("makeIT")) {
            String folderPath = System.getProperty("user.home") + "/Downloads/myfolder";
            String filePath = folderPath + "/testfile.txt";

            File folder = new File(folderPath);
            if (!folder.exists()) {
                boolean folderCreated = folder.mkdirs();
                if (folderCreated) {
                    System.out.println("Folder created: " + folder.getAbsolutePath());
                } else {
                    System.err.println("Failed to create folder.");
                    return;
                }
            }

            File file = new File(filePath);
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getAbsolutePath());
            } else {
                System.out.println("File already exists, appending...");
            }

            FileWriter writer = new FileWriter(file, true);
            writer.write("hi broo\n");
            writer.close();

            System.out.println("Message written to file.");
        } else {
            System.out.println("Unknown message received: " + msg);
        }

        socket.close();
        serverSocket.close();
    }
}
