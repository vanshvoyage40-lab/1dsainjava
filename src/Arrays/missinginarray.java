package Arrays;

public class missinginarray {
    static void main() {

        int[] arr = {1,2,3,5};
        int n = arr.length+1;
        int sum=n*(n+1)/2;
        int arraySum=0;
        for(int ele : arr)
        {
           arraySum +=ele;
    }
        System.out.println(sum-arraySum);


        }
    }


