package strings;

import java.util.Scanner;

public class countvowels {
    static void main() {
        Scanner in=new Scanner(System.in);
        System.out.println("ENTER A WORD");
        String s=in.nextLine();
        int i=0;
        int count =0;
        while(i<s.length())
        {
            char c=s.charAt(i);
            if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
            {

                count ++;

            }
            i++;
        }
        System.out.println(count);
    }
}
