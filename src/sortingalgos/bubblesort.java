package sortingalgos;

public class bubblesort {
    static void main() {
        int[] arr = {1,3,0,4,3,8,9,10,6};
        int n = arr.length;
        boolean issorted =true;
        for (int i=0;i<n-1;i++){
        for (int j = 0; j < n - 1-i; j++) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j+ 1] = temp;
                issorted=true;
            }
        }
        if(issorted==false)
            break;
        }

        for (int ele : arr) {
            System.out.print(ele+" ");
        }
    }

}
