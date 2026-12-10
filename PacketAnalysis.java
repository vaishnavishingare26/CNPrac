//create Packets.csv
//paste -open powershell of pc
@"
eth,AA:BB:CC:DD:EE:01,AA:BB:CC:DD:EE:02,0x0800
ip,192.168.1.1,192.168.1.2,64,4
tcp,5000,8080,100,101
udp,5000,53,40,0x1234
"@ | Set-Content packets.csv -Encoding ASCII
 
    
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

            boolean found = false;

            for(String line : Files.readAllLines(Paths.get(file))) {

                String[] a = line.replace("\uFEFF", "")
                                 .replace("\"", "").split(",");

                // Debugging
                System.out.println(Arrays.toString(a));

                if(!a[0].trim().equalsIgnoreCase(p[ch-1]))
                    continue;

                if(a.length < (ch == 1 ? 4 : 5))
                    continue;

                found = true;

                System.out.println("Source: " + a[1]);
                System.out.println("Destination: " + a[2]);

                switch(ch) {
                    case 1:
                        System.out.println("EtherType: " + a[3]);
                        break;

                    case 2:
                        System.out.println("TTL: " + a[3]);
                        System.out.println("Version: " + a[4]);
                        break;

                    case 3:
                        System.out.println("Sequence: " + a[3]);
                        System.out.println("ACK: " + a[4]);
                        break;

                    case 4:
                        System.out.println("Length: " + a[3]);
                        System.out.println("Checksum: " + a[4]);
                        break;
                }

                System.out.println("----------------");
            }

            if(!found)
                System.out.println("No matching packets found");
        }
    }
}
