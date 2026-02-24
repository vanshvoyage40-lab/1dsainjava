package Arrays;

import java.util.Scanner;

public class secondmax {
    static void main() {
        int [] arr={1,213,34,5,74,4};
        int n= arr.length;
        int max=arr[0];
        int smax=arr[0];
        for(int i=0;i<n;i++) //calculate MAX
        {
            if (arr[i]>max)
            {
                max=arr[i];
            }

        }
        for(int i=0;i<n;i++) //calculate SECOND MAX
        {
            if(arr[i]>smax&&arr[i]!=max)
                smax=arr[i];
        }
        System.out.println(max);
        System.out.println(smax);
    }
}
