package loops;
import java.util.*;
public class vansh {
    static void main() {
        int n;
        Scanner in=new Scanner(System.in);
        System.out.print("ENETER THE NUMBER OF TERMS  =  ");
        n=in.nextInt();
        int c=n;
        for (int i=1;i<=n;i++) {
            System.out.println(i);
            System.out.println(c);
            c--;
            if (c == i)
                break;
        }


        }
    }

