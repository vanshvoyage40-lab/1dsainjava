package if_else;

import java.util.Scanner;

public class ansh {

    static void main() {

        int n;
        Scanner in=new Scanner(System.in);
        System.out.print("ENTER NUMBER =  ");
        n=in.nextInt();

        System.out.println( n%2==0?"EVEN":"ODD");


    }
}
