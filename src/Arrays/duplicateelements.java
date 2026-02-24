package Arrays;

public class duplicateelements {
    static void main() {
        int[] arr = {5, 1, 3, 3, 2, 4};
        int n = arr.length;
        boolean[] flag = new boolean[n];
        for (int i = 0; i < n; i++) {
            int ele = arr[i];
            if (flag[ele] == true) {
                System.out.println("IMPOSTER " + ele);
            } else {


                flag[ele] = true;

            }

        }
    }
}
