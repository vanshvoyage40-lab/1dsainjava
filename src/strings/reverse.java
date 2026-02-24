package strings;

public class reverse {
    static void main() {
        String a="VANSH";
        StringBuilder s=new StringBuilder(a);
        int i=0;
        int j=a.length()-1;
        while (i<=j)
        {
            char temp1 =s.charAt(i);
            char temp2=s.charAt(j);
            s.setCharAt(i,temp2);
            s.setCharAt(j,temp1);
            i++;
            j--;
        }
        System.out.println(s);
    }
}
