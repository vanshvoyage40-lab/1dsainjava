package loops;

import java.util.Scanner;

public class reverse {
    static void main() {

        int n;
        int rev=0;
        Scanner in=new Scanner(System.in);
        System.out.print("ENTER NUMBER : ");
        n=in.nextInt();
        while(n!=0)
        {
            rev=rev*10;
            rev=rev+n%10;
            n=n/10;


        }
        System.out.println("RVERSE NUMBER =  "+ rev);
    }


}
