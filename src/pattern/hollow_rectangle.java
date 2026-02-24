package pattern;

import java.util.Scanner;

public class hollow_rectangle {
    static void main() {
        int r,c;

        Scanner in=new Scanner(System.in);
        System.out.println("ENTER NUMBER OF ROWS AND COLUMNS");
        r=in.nextInt();
        c= in.nextInt();
        for(int i=1;i<=r;i++)
        {

            for(int j=1;j<=c;j++) {
                if (i == 1 || i == r || j == 1 || j == c) {
                    System.out.print("* ");
                }
                else {

                    System.out.print("  ");
                }
            }

            System.out.println();
        }


    }
}
