package strings;

import java.util.Scanner;

public class palindromestring {
    static void main() {
        Scanner in=new Scanner(System.in);
        System.out.println("ENTER A WORD");
        String s=in.nextLine();
        int i=0;
        int j=s.length()-1;
        boolean ispalindrome=  true;
        while(i<=j)
        {
            if(s.charAt(i)!=s.charAt(j)) {
                ispalindrome=false;
                break;

            }
            else {
                i++;
                j--;

            }
        }
        if(ispalindrome)
            System.out.println(s +" is palindrome");
        else System.out.println(s+" is not palindrome");
    }
}
