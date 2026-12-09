//create Packets.csv
//paste -
//Protocols,Source,Destination
//eth:ip:tcp,192.168.1.1,192.168.1.2
//eth:ip:udp,192.168.1.2,192.168.1.3

import java.util.*;
import java.nio.file.*;

class PacketAnalysis {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter CSV filename: ");
        String file = sc.next();

        String[] p = {"eth", "ip", "tcp", "udp"};

        while(true) {
            System.out.println("1.Ethernet 2.IP 3.TCP 4.UDP 5.Exit");
            int ch = sc.nextInt();

            if(ch == 5) break;
            if(ch < 1 || ch > 4) continue;

            for(String line : Files.readAllLines(Paths.get(file)))
                if(line.split(",")[0].contains(p[ch-1]))
                    System.out.println(line);
        }
    }
}
