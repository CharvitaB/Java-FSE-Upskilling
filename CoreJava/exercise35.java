import java.net.*;
import java.io.*;

public class Exercise35 {

    public static void main(String[] args)
            throws Exception {

        ServerSocket server =
                new ServerSocket(5000);

        Socket socket =
                server.accept();

        DataInputStream in =
                new DataInputStream(
                        socket.getInputStream()
                );

        System.out.println(
                in.readUTF()
        );

        server.close();
    }
}