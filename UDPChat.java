//Terminal1-Enter own and receiver port:5000 5001
//Terminal 2 -Enter own and receiver port:5001 5000

import java.net.*;
import java.util.*;

class UDPChat {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter own and receiver port:");
        int port = sc.nextInt(), rport = sc.nextInt();
        sc.nextLine();

        DatagramSocket ds = new DatagramSocket(port);
        InetAddress ip = InetAddress.getByName("localhost");

        // Receiving
        new Thread(() -> {
            try {
                while (true) {
                    byte[] b = new byte[1024];
                    DatagramPacket p = new DatagramPacket(b, b.length);
                    ds.receive(p);
                    System.out.println("Received: " +
                        new String(b, 0, p.getLength()));
                }
            } catch (Exception e) {}
        }).start();

        // Sending
        while (true) {
            String msg = sc.nextLine();
            if (msg.equals("exit")) break;

            byte[] b = msg.getBytes();
            ds.send(new DatagramPacket(b, b.length, ip, rport));
        }
        ds.close();
    }
}
