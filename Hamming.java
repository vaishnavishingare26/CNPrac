import java.net.*;
import java.io.*;
import java.util.*;

class Hamming {
    static int[] h = new int[12];

    static void show(String msg) {
        System.out.print(msg);
        for(int i=1; i<=11; i++)
            System.out.print(h[i]);
        System.out.println();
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
            System.out.print("Enter character: ");
            int a = sc.next().charAt(0);

            for(int i=1; i<=11; i++)
                if(i!=1 && i!=2 && i!=4 && i!=8) {
                    h[i] = a%2;
                    a /= 2;
                }

            for(int p=1; p<=8; p*=2)
                for(int i=1; i<=11; i++)
                    if((i&p)!=0 && i!=p)
                        h[p] ^= h[i];

            show("Encoded Data: ");
            for(int i=1; i<=11; i++)
                out.println(h[i]);

        } else {
            for(int i=1; i<=11; i++)
                h[i] = in.nextInt();

            show(msg:"Original Data:  ");

            System.out.print("Enter error position: ");
            int e = sc.nextInt();
            if(e!=0) h[e] ^= 1;

            show(msg:"Wrong Data:     ");

            int error = 0;
            for(int i=1; i<=11; i++)
                if(h[i]==1) error ^= i;

            System.out.println("Error Position: "+error);
            if(error!=0) h[error] ^= 1;

            show(msg:"Corrected Data: ");
        }
        s.close();
    }
}
