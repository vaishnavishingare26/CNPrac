import java.util.*;
import java.net.*;
import java.io.*;

class OneBit
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("1.Sender 2.Receiver");
        int ch = sc.nextInt();

        Socket s = ch == 1
            ? new Socket("localhost", 5000)
            : new ServerSocket(5000).accept();

        Scanner in = new Scanner(s.getInputStream());
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        int bit = 0;

        if(ch == 1)
        {
            System.out.println("Enter No. of frames");
            int n = sc.nextInt();

            for(int i = 0; i < n;)
            {
                out.println(bit);
                System.out.println("Sent " + bit);

                if(in.nextInt() == bit)
                {
                    System.out.println("ACK " + bit);
                    bit = 1 - bit;
                    i++;
                }
                else
                    System.out.println("Resending...");
            }

            out.println(-1);
        }
        else
        {
            while(true)
            {
                int f = in.nextInt();

                if(f == -1) break;

                System.out.println("Received " + f);
                System.out.println("Send ACK? (1.Yes 0.No)");

                if(sc.nextInt() == 1)
                    out.println(f);
                else
                    out.println(-1);
            }
        }

        s.close();
    }
}