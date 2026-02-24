package Arrays;
import java.sql.SQLOutput;
import java.util.Scanner;

public class sumofelements {
    static void main() {
        Scanner in=new Scanner(System.in);
        int n;


        int sum=0;
        System.out.println("ENTER SIZE OF ARRAY");
        n=in.nextInt();
        int []arr=new int[n];
        System.out.println("ENTER ELEMENTS OF ARRAY");
        for (int i=0;i< arr.length ;i++)
        {
            arr[i]=in.nextInt();
            sum+=arr[i];        }
        System.out.println("SUM OF ARRAY ELEMENTS ="+sum);


    }
}
