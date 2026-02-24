package Arrays;


import java.util.Arrays;

public class copy {
    static void main() {
        int []arr={1,2,3,4,5};
        int[]shallow=arr; //shallow copy both points to original
        System.out.println(arr[1]);
        shallow[1]=4;
        System.out.println(shallow[1]);
        int []deep= Arrays.copyOf(arr,arr.length); //deep copy different copy
        deep[1]=8;
        System.out.println(deep[1]);

    }
}
