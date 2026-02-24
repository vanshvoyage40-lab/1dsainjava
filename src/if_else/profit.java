package if_else;

import java.util.Scanner;

public class profit {
    static void main() {
        int sp,cp,profit,loss;
        Scanner in= new Scanner(System.in);
        System.out.print("ENTER COST PRICE =");
        cp=in.nextInt();
        System.out.print("ENTER THE SELLING PRICE =");
        sp=in.nextInt();
        if(sp>cp)
        {
            System.out.println("PROFIT =  "+(sp-cp));
        }
        else if (cp>sp)
        {
            System.out.println("LOSS = "+(cp-sp));
        }
        else
        {
            System.out.println("NO PROFIT OR LOSS");
        }
    }
}
