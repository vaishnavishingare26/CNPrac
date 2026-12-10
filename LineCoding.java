import javax.swing.*;
import java.awt.*;
import java.util.*;

class LineCoding extends JPanel {
    static String d;

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        String[] name = {"Unipolar NRZ", "Polar NRZ",
            "NRZ Inverted", "Bipolar",
            "Manchester", "Differential Manchester"};

        for(int i=0; i<6; i++) {
            int h=80+i*110, x=60, prev=0, level=-1, alt=1;

            g.setColor(Color.BLACK);
            g.drawString(name[i],20,h-55);
            g.drawString("+V",20,h-20);
            g.drawString("0",20,h);
            g.drawString("-V",20,h+20);

            for(int j=0; j<d.length(); j++) {
                int b=d.charAt(j)-'0', a=0, c=0;

                g.setColor(Color.BLACK);
                g.drawString(""+b,x+17,h-35);

                switch(i) {
                    case 0: a=c=b; break;
                    case 1: a=c=b==1?1:-1; break;
                    case 2: if(b==1) level=-level; a=c=level; break;
                    case 3: a=c=b==0?0:alt; if(b==1) alt=-alt; break;
                    case 4: a=b==1?-1:1; c=-a; break;
                    case 5: if(b==0) level=-level; a=level; c=-a; level=c; break;
                }

                g.setColor(Color.BLUE);
                if(j>0)
                    g.drawLine(x,h-prev*20,x,h-a*20);

                g.drawLine(x,h-a*20,x+20,h-a*20);
                g.drawLine(x+20,h-a*20,x+20,h-c*20);
                g.drawLine(x+20,h-c*20,x+40,h-c*20);

                prev=c;
                x+=40;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter binary data: ");
        d=sc.next();

        JFrame f=new JFrame("Line Coding");
        f.add(new LineCoding());
        f.setSize(Math.max(600,100+d.length()*40),720);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
