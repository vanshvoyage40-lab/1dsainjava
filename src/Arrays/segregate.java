package Arrays;

public class segregate {
    static void main() {
        int i,j;
        int [] arr ={1,1,0,1,1,0,1,0,0};
        int n= arr.length;
        i=0;
        j=n-1;
        while(i<j)
        {
            if (arr[i]==0)
                i++;
           else if(arr[j]==1)
                j--;
           else if(arr[i]==1&&arr[j]==0)
                arr[i]=0;
            arr[j]=1;
            i++;
            j--;
        }
        for (int e:arr)
            System.out.print(e+" ");
    }
}
