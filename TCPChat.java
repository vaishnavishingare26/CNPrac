//- Terminal 1 → Server
//- Terminal 2 → Client 1
//- Terminal 3 → Client 2


import java.net.*;
import java.io.*;
import java.util.*;

class TCPChat {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("1.Client 2.Server");
        int ch = sc.nextInt();
        sc.nextLine();

        if(ch == 2) {
            ServerSocket ss = new ServerSocket(5000);
            System.out.println("Server Started");

            while(true) {
                Socket s = ss.accept();

                new Thread(() -> {
                    try {
                        Scanner in = new Scanner(s.getInputStream());

                        while(in.hasNextLine())
                            System.out.println("Client: " + in.nextLine());

                        s.close();
                    } catch(Exception e) {}
                }).start();
            }
        }
        else {
            Socket s = new Socket("localhost", 5000);
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            while(true) {
                String msg = sc.nextLine();
                if(msg.equals("exit")) break;
                out.println(msg);
            }

            s.close();
        }
    }
}
