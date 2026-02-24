package pattern;

import java.util.Scanner;

public class starplus {
    static void main() {

        int n;
        Scanner in=new Scanner(System.in);
        System.out.print("ENTER NUMBER  ");
        n=in.nextInt();
        for(int i=1;i<=n;i++)
        {
            for (int j=1;j<=n;j++)
            {
                if(i==n/2+1||j==n/2+1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }


    }
}
