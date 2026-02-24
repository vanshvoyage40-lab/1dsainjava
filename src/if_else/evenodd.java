package if_else;

import java.util.Scanner;

public class evenodd {
    static void main() {
        int a;
        System.out.print("ENTER A INTEGER NUMBER =");
        Scanner in = new Scanner(System.in);
        a=in.nextInt();
        if(a%2==0)
        {
            System.out.println("GIVEN NUMBER IS EVEN ="+a);
        }
        else {
            System.out.println("GIVEN NUMBER IS ODD ="+a);
        }
    }
}
