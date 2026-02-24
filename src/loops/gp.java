package loops;

import java.util.Scanner;

public class gp {

    static void main() {
        int r=2;   //common ratio
        int a=2;

        int n;  // gp = a n= a*r^n-1
        Scanner in = new Scanner(System.in);
        System.out.print("ENTER THE NUMBER OF TERMS =");
        n=in.nextInt();
        for (int i=1;i<=n;i++)
        {
            System.out.println(a);
            a*=r;
        }
    }
}
