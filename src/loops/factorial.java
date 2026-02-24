package loops;

import java.util.Scanner;

public class factorial {

    static void main() {

        int fact =1;
        int n;
        Scanner in=new Scanner(System.in);
        System.out.print("Enter  a number =  ");
        n=in.nextInt();
        for(int i=1;i<=n;i++)
        {
            fact*=i;
        }
        System.out.println("FACTORIAL OF NUMBER ="+fact


































        );
    }
}
