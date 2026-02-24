package pattern;

import java.util.Scanner;

public class starrectangle {
    static void main() {

        int r,c;
        Scanner in=new Scanner(System.in);
        System.out.println("Enter rows and columns ");
        r= in.nextInt();
        c= in.nextInt();
        for(int i=1;i<=r;i++)//kitni lines hogi
        {
            for(int j=1;j<=c;j++)//har line ma kitna stars hoga
            {
                System.out.print("* ");
            }
            System.out.println();

        }

    }
}
