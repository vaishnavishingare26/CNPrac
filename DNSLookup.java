import java.net.*;
import java.util.*;

class DNSLookup {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("1.URL to IP  2.IP to URL");
        int ch = sc.nextInt();

        System.out.println("Enter URL/IP:");
        InetAddress a = InetAddress.getByName(sc.next());

        if(ch == 1)
            System.out.println(a.getHostAddress());
        else
            System.out.println(a.getHostName());
    }
}