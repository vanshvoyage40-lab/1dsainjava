package loops;

import java.util.Scanner;

public class power {
    static void main() {
        int a,b;
        Scanner in=new Scanner(System.in);
        System.out.print("ENTER FIRST NUMBER A = ");
        a= in.nextInt();
        System.out.print("ENTER SECOND NUMBER B =");
        b=in.nextInt();
        int  pow=1;
        for(int i=1; i<=b;i++)
        {
            pow*=a;
        }
        System.out.println(a+" raised to the power "+b+"  is  "+pow);
    }
}
