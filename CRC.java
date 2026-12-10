
import java.net.*;
import java.io.*;
import java.util.*;

class CRC {
    static String crc(String d, String k) {
        char[] a = d.toCharArray();

        for(int i=0; i<=a.length-k.length(); i++)
            if(a[i]=='1')
                for(int j=0; j<k.length(); j++)
                    a[i+j] = (a[i+j]==k.charAt(j))?'0':'1';

        return new String(a).substring(a.length-k.length()+1);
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
            System.out.print("Enter data: ");
            String d = sc.next();

            System.out.print("Enter generator: ");
            String k = sc.next();

            String c = d + crc(d+"0".repeat(k.length()-1),k);

            System.out.println("Encoded Data: "+c);
            System.out.print("Enter error 1.Yes 0.No: ");

            if(sc.nextInt()==1)
                c = (c.charAt(0)=='1'?"0":"1")+c.substring(1);

            out.println(k);
            out.println(c);

        } else {
            String k = in.next();
            String d = in.next();

            String r = crc(d,k);
            System.out.println("Received Data: "+d);
            System.out.println("Remainder: "+r);

            System.out.println(r.equals("0".repeat(k.length()-1))
                    ?"No Error":"Error Detected");
        }
        s.close();
    }
}
