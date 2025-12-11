package client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class MyClient {
    public static void main(String[] args) throws IOException {
        System.out.println("Je me connecte au serveur ");
        Socket socket = new Socket("localhost",9098);
        InputStream is = socket.getInputStream();
        OutputStream os = socket.getOutputStream();
        Scanner sc = new Scanner(System.in);
        System.out.println("Saisir un nombre :");
        int nb = sc.nextInt();
        System.out.println("J'envoie le nombre "+nb+" au serveur");
        os.write(nb);
        System.out.println("J'attend la reponse de serveur...");
        int res = is.read();
        System.out.println("La reponse de serveur est : "+res);
    }
}
