package client;
import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class ClientUDP {
    public static void main(String[] args) throws IOException {
    	try {
    	DatagramSocket socket = new DatagramSocket() ;
			Scanner sc = new Scanner(System.in);
				System.out.println("entrez votre nom d'utilsateur: ");
				String nom = sc.nextLine();
				InetAddress serveurAdresse = InetAddress.getByName("localhost");
				int port = 1234;
				while(true) {
					System.out.println("entrez votre message: ");
					String msg = sc.nextLine();
					String msgfinal ="["+ nom + "] : " + msg ;
					byte buffer[]= msgfinal.getBytes();
					DatagramPacket donneesEmises = new DatagramPacket(buffer , buffer.length , serveurAdresse,port);
					socket.send(donneesEmises);
					System.out.println("message envoyer !");
					
 }
			}catch (Exception e) {
	            System.err.println("Erreur Client : " + e.getMessage());
		}
    	
    }
}

