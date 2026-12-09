import java.net.*;
import java.util.*;
import java.io.*;

class GoBackN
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
            System.out.println("Enter Frames and Window size");

            int n = sc.nextInt(), w = sc.nextInt();
            int i = 0;

            while(i < n)
            {
                int end = Math.min(i+w, n);

                out.println(end-i);

                for(int j = i; j < end; j++)
                {
                    out.println(j);
                    System.out.println("Sent: " + j);
                }

                i = in.nextInt();
                System.out.println("Next expected: " + i);
            }

            out.println(0);
        }
        else
        {
            int expected = 0;

            System.out.print("Enter lost Frame: ");
            int lost = sc.nextInt();

            while(true)
            {
                int count = in.nextInt();

                if(count == 0) break;

                for(int j = 0; j < count; j++)
                {
                    int f = in.nextInt();

                    if(f == lost)
                    {
                        System.out.println("Lost: " + f);
                        lost = -1;
                    }
                    else if(f == expected)
                    {
                        System.out.println("Accepted: " + f);
                        expected++;
                    }
                    else
                        System.out.println("Discarded: " + f);
                }

                out.println(expected);
            }
        }

        s.close();
    }
}