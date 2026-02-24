package loops;

import java.util.Scanner;

public class countdigits {

    static void main() {
        int n;

        int count =0;
        Scanner in=new Scanner(System.in);
        System.out.print("ENTER A INTEGER NUMBER : ");
        n=in.nextInt();
        if(n==0)
            n=1;
        while(n!=0)
        {
            n/=10;
            count++;



        }
        System.out.println("DIGITS OF A NUMBER :"+  count);
    }
}
