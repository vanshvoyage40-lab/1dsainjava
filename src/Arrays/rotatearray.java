package Arrays;

import java.util.Scanner;

public class rotatearray {
    static void main() {
        int[] arr = {1, 2, 2, 33, 22, 45};
        int n = arr.length;
        Scanner in = new Scanner(System.in);
        System.out.println("ENETR NUMBER OF ROTATIONS");
        int d = in.nextInt();
        rev(arr, 0, d - 1);
        rev(arr, d, n - 1);
        rev(arr,0,n-1);
        System.out.println("ROTATED ARRAY ");
                for(int e:arr)
            System.out.print(e+" ");

    }

    public static void rev(int[] arr, int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
}

