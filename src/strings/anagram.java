package strings;

import java.util.Arrays;

public class anagram {
    static void main() {
        boolean flag=true;
        String a="NOTES";
        String b="STONE";
        char[]arr1=a.toCharArray();
        char[]arr2=b.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        for(int i=0;i< arr1.length;i++)
        {
            if(arr1[i]!=arr2[i])
            {
                flag=false;
                break;
            }
        }
        if(flag)

        System.out.println("WORD IS  ANAGRAM");
        else
            System.out.println("WORD IS NOT ANAGRAM");
    }
}
