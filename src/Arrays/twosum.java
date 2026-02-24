package Arrays;

public class twosum {


    public static boolean twosum(int[] arr, int target) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    return true;

                }
            }
        }
        return false;
    }

    static void main() {


        int[] arr = {1, 4, 45, 6, 10, 8};
      boolean a=  twosum(arr,16);
        if (a) {
            System.out.println("TWO SUM");
        }
        else {
            System.out.println("FAILED");
        }


    }
}





