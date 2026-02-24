package Methods;

import java.util.Scanner;

public class functions {
    public static void MAX(int a,int b,int c)
    {

        if(a>=b && a>=c)
        {
            System.out.println(a);
        }
        else if(b>=a && b>=c)
        {
            System.out.println(b);
        }
        else {
            System.out.println(c);
        }
    }

    static void main() {
        Scanner in=new Scanner (System.in);
        int a,b,c;
        System.out.println("ENTER THREEE NUMBER");
        a=in.nextInt();
        b= in.nextInt();
        c= in.nextInt();
        System.out.println();
        MAX(a,b,c);
    }
}
