package sortingalgos;

import java.util.Arrays;

public class binarysearch {
    static void main() {
        int[] arr = {1, 6, 2, 34, 6, 8, 0, 0, 4, 11, 6, 5};
        Arrays.sort(arr);
        for(int e:arr)
            System.out.print(e+" ");
        System.out.println();
        int low = 0, high = arr.length - 1;
        int target = 4;

        while(low<=high) {
            int mid=(low+high)/2;
            if (target ==arr[ mid]) {
                System.out.println(mid);
                break;
            } else if (target < arr[mid]) {
                high = mid - 1;

            } else {
                low = mid + 1;
            }

        }
    }
}
