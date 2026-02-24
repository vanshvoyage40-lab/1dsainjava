package loops;

import java.util.Scanner;

public class sumofdigits {
    static void main() {
        Scanner in=new Scanner(System.in);
        int n;
        System.out.print("ENTER NUMBER = ");
        n=in.nextInt();
        int sum=0;

        while(n!=




                0)
        {

            sum+=n%10;
            n/=10;

        }
        System.out.println("SUM OF DIGITS =  "+  sum);
    }
}
