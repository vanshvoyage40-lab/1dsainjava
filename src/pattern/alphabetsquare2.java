package pattern;


import java.util.Scanner;

public class alphabetsquare2 {

    static void main() {
        int n;
        Scanner in=new Scanner(System.in);
        System.out.print("ENTER A NUMBER  ");
        n= in.nextInt();

        for (int i=1; i<=n;i++)
        {
            for (int j=1;j<=n;j++)
            {

                System.out.print((char)(i+64)+" ");

            }
            System.out.println();
        }
    }
}


