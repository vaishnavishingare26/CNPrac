import java.net.*;
import java.util.*;
import java.io.*;

class SelectiveRepeat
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

        if(ch == 1)
        {
            System.out.print("Enter frames & window size: ");
            int n = sc.nextInt(), w = sc.nextInt();

            for(int i = 0; i < n; i += w)
            {
                int end = Math.min(i+w, n);

                for(int j = i; j < end; j++)
                {
                    out.println(j);
                    System.out.println("Sent: " + j);
                }

                for(int j = i; j < end; j++)
                {
                    if(in.nextInt() == -1)
                    {
                        out.println(j);
                        System.out.println("Resent: " + j);
                        in.nextInt();
                    }
                }
            }

            out.println(-1);
        }
        else
        {
            System.out.print("Enter lost Frame: ");
            int lost = sc.nextInt();

            Set<Integer> buffer = new TreeSet<>();

            while(true)
            {
                int f = in.nextInt();

                if(f == -1) break;

                if(f == lost)
                {
                    System.out.println("Lost: " + f);
                    out.println(-1);
                    lost = -1;
                }
                else
                {
                    buffer.add(f);
                    System.out.println("Accepted: " + f);
                    out.println(f);
                }
            }

            System.out.println("All frames: " + buffer);
        }

        s.close();
    }
}