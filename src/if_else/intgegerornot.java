package if_else;

import java.util.Scanner;

public class intgegerornot {
    static void main() {
        double a ;
        Scanner in=new Scanner(System.in);
        System.out.println("ENTER A NUMBER");
        a=in.nextDouble();
        int x = (int)a;
        if(a-x==0)
        {
            System.out.println("GIVEN NUMBER IS INTEGER");
        }
        else {
            System.out.println("GIVEN NUMBER IS NOT INTEGER");
        }
    }
}
