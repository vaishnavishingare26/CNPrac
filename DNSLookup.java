import java.net.*;
import java.util.*;

class DNSLookup {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("1.URL to IP  2.IP to URL  3.Exit");
            int ch = sc.nextInt();

            if(ch == 3)
                break;

            System.out.println("Enter URL/IP:");
            InetAddress a = InetAddress.getByName(sc.next());

            if(ch == 1)
                System.out.println(a.getHostAddress());
            else if(ch == 2)
                System.out.println(a.getHostName());
        }
        System.out.println("Program Exited");
    }
}
