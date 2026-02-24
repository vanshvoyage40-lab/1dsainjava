package strings;

import java.util.Scanner;

public class count_digits {
    static void main() {
        Scanner in=new Scanner(System.in);
        System.out.print("ENTER A NUMBER: ");
        int n= in.nextInt();
        String s=Integer.toString(n);
        System.out.println("NUMBER OF DIGITS = "+s.length());
    }
}
