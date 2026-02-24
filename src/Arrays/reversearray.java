package Arrays;

public class reversearray {
    static void main() {


        int[] arr = {1, 2, 41, 5, 3, 56, 9};
        int n= arr.length;

        for (int e : arr) {
            System.out.print(e+" ");
        }
        int i=0,j=n-1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        System.out.println();
        for (int a : arr) {
            System.out.print(a+" ");
        }
    }
}
