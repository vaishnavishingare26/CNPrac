import java.net.*;
import java.io.*;
import java.util.*;

class CRC {
    static String crc(String d) {
        char[] a = d.toCharArray();
        String key = "1001";

        for(int i = 0; i <= a.length-4; i++)
            if(a[i] == '1')
                for(int j = 0; j < 4; j++)
                    a[i+j] = a[i+j] == key.charAt(j) ? '0' : '1';

        return new String(a).substring(a.length-3);
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("1.Sender 2.Receiver");
        int ch = sc.nextInt();

        Socket s = ch == 1 ? new Socket("localhost", 5000)
                           : new ServerSocket(5000).accept();

        Scanner in = new Scanner(s.getInputStream());
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        if(ch == 1) {
            System.out.println("Enter data:");
            String d = sc.next();

            String c = d + crc(d + "000");
            System.out.println("Encoded: " + c);

            System.out.println("Introduce Error? 1.Yes 0.No");

            if(sc.nextInt() == 1)
                c = (c.charAt(0) == '1' ? "0" : "1") + c.substring(1);

            out.println(c);
        }
        else {
            String d = in.next();
            System.out.println("Received: " + d);

            if(crc(d).equals("000"))
                System.out.println("No Error");
            else
                System.out.println("Error Detected");
        }
        s.close();
    }
}