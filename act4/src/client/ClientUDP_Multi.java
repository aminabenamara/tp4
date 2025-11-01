package client;

import java.net.*;
import java.util.Scanner;

public class ClientUDP_Multi {
    public static void main(String argv[]) throws Exception {
        try (DatagramSocket socket = new DatagramSocket()) {
			InetAddress serveurAdresse = InetAddress.getByName("localhost");
			int port = 1234;

			try (Scanner sc = new Scanner(System.in)) {
				System.out.print("Entrez votre nom d'utilisateur : ");
				String nom= sc.nextLine();

				
				Thread reception = new Thread(() -> {
				    byte[] buffer = new byte[1024];
				    while (true) {
				        try {
				            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
				            socket.receive(packet);
				            String msg = new String(packet.getData(), 0,packet.getLength());
				            System.out.println("message recu" + msg);
				        } catch (Exception e) {
				            e.printStackTrace();
				        }
				    }
				});
				reception.start();

				while (true) {
				    System.out.print("Votre message : ");
				    String msg = sc.nextLine();
				    String msgFinal = "[" + nom + "] : " + msg;

				    byte[] data = msgFinal.getBytes();
				    DatagramPacket packet = new DatagramPacket(data, data.length, serveurAdresse, port);
				    socket.send(packet);
				}
			}
		}
    }
}
