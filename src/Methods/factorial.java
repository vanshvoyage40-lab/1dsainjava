package Methods;
import java.util.Scanner;

public class factorial {
    public static int fact(int a)
    {
        int factorial =1;
        for(int i=1;i<=a;i++)
        {
            factorial*=i;
        }
        return factorial;

    }

    static void main() {
        Scanner in=new Scanner (System.in);
        int n,r;
        System.out.println("ENTER TWO NUMBERS");
        n=in.nextInt();
        r=in.nextInt();
        int ncr =fact(n)/fact(r)*fact(n-r);
        int npr=fact(n)/fact(n-r);
        System.out.println("NUMBER OF COMBINATONS="+ncr);
        System.out.println("NUMBER OF PERMUTATIOONS="+npr);



}

}
