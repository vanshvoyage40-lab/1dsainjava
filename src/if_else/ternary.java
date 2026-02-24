package if_else;

import java.util.Scanner;

public class ternary {

    static void main() {

        Scanner in=new Scanner(System.in);
        int n;
        System.out.print("ENTER POSITIVE INTEGER =");
        n=in.nextInt();
        System.out.println(n+"  "+((n%2==0)?"EVEN":"ODD"));
        int a=  n>=0 ?1:0;  //condition?sach:jhooth
        System.out.println(a);
    }
}
