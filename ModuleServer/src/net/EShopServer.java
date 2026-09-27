package net;

import domain.EShop;
import domain.IEShop;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class EShopServer {
    public static void main(String[] args) throws IOException {
        IEShop shop = new EShop("ESHOP");

        EShopServer eshopServer = new EShopServer(9999);

        //hab es jetzt so verstanden, dass dieser Teil im Konsttuktor muss
        ServerSocket ss = new ServerSocket(9999);
        System.out.println("Server laeuft und wartet auf eingehende Verbindungen!");


//        while(true) {
//            Socket s = ss.accept();
//
//            ClientRequestProcessor c = new ClientRequestProcessor(s, eshop);
//
//            // Parallele Abarbeitung des Clients starten
//            Thread t = new Thread(c);
//            t.start();
//
//            System.err.println("Client verbunden!");
//        }
    }
    public EShopServer(int port) throws IOException {
    //Konstruktor zur Erzeugung eines server-seitigen Sockets, der an den spezifizierten Port
        //gebunden wird
         //this.ss = new ServerSocket(port);
        System.out.println("Server laeuft und wartet auf eingehende Verbindungen!");
    }

//    public Socket accept() throws IOException {
//    // Wartet auf Verbindungsanfragen, nimmt diese an und gibt ein Socket-Objekt zur
//            //Kommunikation mit der Client-Seite zurück
//            //▪ Die Methode blockiert den weiteren Programmablauf, bis sich ein Client verbunden hat bzw.
//            //Verbindung hergestellt wurde
//    return serverSocket.accept();
//    }

    public void close() throws IOException {
        // Schließt den server-seitigen Socket einschließlich aller offenen Verbindungen
        //serverSocket.close();
    }

}
