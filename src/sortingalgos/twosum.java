package sortingalgos;

import java.util.Arrays;

public class twosum {

  public static boolean twosum(int arr[],int t)
    {
        Arrays.sort(arr);
        int i=0, j=arr.length-1;
        while(i<j)
        {
            if(arr[i]+arr[j]==t)
                return true;
            else if (arr[i]+arr[j]<t)
                i++;
            else
                j--;

            }
        return false;
        }

    static void main() {
        int []arr={0,1,8,3,1,0,5};
        int target=11;
        boolean flag=twosum(arr,target);
        if(flag==true)
            System.out.println("TARGET FOUND");
        else
            System.out.println("TARGET NOT FOUND");
    }
    }

