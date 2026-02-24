package loops;

import java.util.Scanner;

public class ap {


    static void main() {

        int n; //AP PROGRESSION
        Scanner in=new Scanner(System.in);
        System.out.println("ENTER THE NUMBER OF TERMS=");
        n=in.nextInt();
        for(int i=2; i<=3*n-1;i+=3)
        /* a n= a+(n-1)d    d=3        */

        {
            System.out.println("AP TERM ="+i);


        }
    }
}
