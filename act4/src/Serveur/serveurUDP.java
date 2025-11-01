package Serveur;
import java.io.IOException;
import java.net.*;
public class serveurUDP {
	static byte buffer[]=new byte[1234];
    public static void main(String[] args) throws IOException {
    	try (DatagramSocket socket = new DatagramSocket(1234)) {
			System.out.println("Serveur demare sur le port 1234");
			while(true) {
				DatagramPacket packet= new DatagramPacket(buffer, buffer.length);
				socket.receive(packet);
				int taille = packet.getLength();
				String msg = new String(packet.getData(),0, taille);
				System.out.println("message recu de "+packet.getAddress().getHostAddress()+":"+packet.getPort());
				System.out.println("le contenu : "+msg);
			}
		}
    	
    
}
}
