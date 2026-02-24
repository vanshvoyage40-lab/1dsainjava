package if_else;

import java.util.Scanner;

public class triangle {


    static void main() {
        Scanner in=new Scanner(System.in);
        System.out.println("ENTER FIRST SIDE OF TRIANGLE=");
        int a=in.nextInt();
        System.out.println("ENTER SECOND SIDE OF TRIANGLE=");
        int b=in.nextInt();
        System.out.println("ENTER THIRD SIDE OF TRIANGLE=");
        int c =in.nextInt();
        if(a+b>c && b+c>a && c+a>c)
        {
            System.out.println("VALID TRAINGLE");
        }
        else {
            System.out.println("INVALIID TRIANGLE");
        }
    }
}
