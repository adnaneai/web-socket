package server;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class MyServer {
    public static void main(String[] args) throws IOException {
        ServerSocket ss = new ServerSocket(9098);
        System.out.println("J'attend la connexion...");
        Socket socket = ss.accept();
        InputStream is = socket.getInputStream();
        OutputStream os = socket.getOutputStream();
        System.out.println("J'attend le client envoie un octet");
        int nb = is.read();
        System.out.println("j'ai reçu un nombre "+nb);
        int res=nb*5;
        System.out.println("J'envoie la reponse");
        os.write(res);
        socket.close();
    }
}
