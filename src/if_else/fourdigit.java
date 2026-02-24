package if_else;

import java.util.Scanner;

public class fourdigit {
    static void main() {
        int n ;
        Scanner in = new Scanner(System.in);
        System.out.print("ENTER A FOUR DIGIT NUMBER    =");
        n=in.nextInt();

        if(n>999&&n<10000)
            System.out.println("IT IS 4 DIGIT NUMBER");
        else System.out.println("IT NOT 4 DIGIT NUMBER");
    }
}
