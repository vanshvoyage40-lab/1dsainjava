package pattern;

import java.util.Scanner;

public class verticallyflipped {
    static void main() {
        Scanner in=new Scanner(System.in);
        int n;
        System.out.println("ENTER ");
        n= in.nextInt();
        for(int i=1; i<=n;i++)
        {
            for(int j=1;j<=n-i;j++) //spaces
            {
                System.out.print("  ");
            }
            for (int j=1;j<=i;j++)//stars
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
