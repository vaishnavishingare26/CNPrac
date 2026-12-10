import java.net.*;
import java.io.*;
import java.util.*;

class CRC {
    static String crc(String d, String key) {
        char[] a = d.toCharArray();
        int k = key.length();

        for(int i=0; i<=a.length-k; i++)
            if(a[i]=='1')
                for(int j=0; j<k; j++)
                    a[i+j] = a[i+j]==key.charAt(j)
                             ? '0' : '1';

        return new String(a).substring(a.length-k+1);
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("1.Sender 2.Receiver");
        int ch = sc.nextInt();

        Socket s = ch==1 ? new Socket("localhost",5000)
                         : new ServerSocket(5000).accept();

        Scanner in = new Scanner(s.getInputStream());
        PrintWriter out = new PrintWriter(s.getOutputStream(),true);

        if(ch==1) {
            System.out.println("Enter data:");
            String d = sc.next();

            System.out.println("Enter generator:");
            String key = sc.next();

            String z = "0".repeat(key.length()-1);
            String c = d + crc(d+z,key);

            System.out.println("Encoded Data: "+c);
            System.out.println("Introduce Error? 1.Yes 0.No");

            if(sc.nextInt()==1)
                c = (c.charAt(0)=='1' ? "0" : "1")
                     + c.substring(1);

            System.out.println("Sending Data: "+c);

            out.println(key); // Generator send
            out.println(c);   // Data send

        } else {
            String key = in.next(); // Generator receive
            String d = in.next();   // Data receive

            System.out.println("Generator: "+key);
            System.out.println("Received Data: "+d);

            String r = crc(d,key);
            System.out.println("Remainder: "+r);

            if(r.equals("0".repeat(key.length()-1)))
                System.out.println("No Error");
            else
                System.out.println("Error Detected");
        }
        s.close();
    }
}
