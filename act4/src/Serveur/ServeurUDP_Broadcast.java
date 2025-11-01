package Serveur;

import java.io.IOException;
import java.net.*;
import java.util.HashSet;
import java.util.Set;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;

public class ServeurUDP_Broadcast {
	static byte buffer[]=new byte[1234];
	static Set<SocketAddress> clients = new HashSet<>();
    public static void main(String[] args) throws IOException {
    	DatagramSocket socket = new DatagramSocket(1234);
            System.out.println("serveur demare sur le port 1234 ");
            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                int taille = packet.getLength();
                String msg = new String(packet.getData(),0, taille);
                SocketAddress expediteur = packet.getSocketAddress();
                clients.add(expediteur ); 
                System.out.println(" message recu de  " + expediteur  + " : " + msg);
                for (SocketAddress client : clients) {
                    if (!client.equals(expediteur)) {
                        byte[] data =msg.getBytes();
                        DatagramPacket envoi = new DatagramPacket(data , data.length,client);
                        socket.send(envoi);
                    }
                }
            }

    }
}
