import java.net.*;
import java.util.*;
import java.io.*;

class Calculator {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        System.out.println("1.Client 2.Server");
        int ch = sc.nextInt();

        Socket s = ch == 1
            ? new Socket("localhost", 5000)
            : new ServerSocket(5000).accept();

        Scanner in = new Scanner(s.getInputStream());
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        if(ch == 1) {
            System.out.println("Enter operator (+,-,*,/,sin,cos,tan)");
            String op = sc.next();

            System.out.println("Enter number or angle:");
            double a = sc.nextDouble(), b = 0;

            if("+-*/".contains(op)) {
                System.out.println("Enter second number:");
                b = sc.nextDouble();
            }

            out.println(op + " " + a + " " + b);
            System.out.println("Result: " + in.next());
        }
        else {
            String op = in.next();
            double a = in.nextDouble(), b = in.nextDouble();
            double r = Math.toRadians(a), ans = 0;

            switch(op) {
                case "+": ans = a+b; break;
                case "-": ans = a-b; break;
                case "*": ans = a*b; break;
                case "/": ans = a/b; break;
                case "sin": ans = Math.sin(r); break;
                case "cos": ans = Math.cos(r); break;
                case "tan": ans = Math.tan(r); break;
                default: ans = Double.NaN;
            }

            out.println(ans);
        }
        s.close();
    }
}