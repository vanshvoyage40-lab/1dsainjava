package Basic_cheeze;

public class printingnumbers
{
    static void main() {

        System.out.println(69+1);
        System.out.println("69+1");
        //promotion to double and type casting
        int r= 10;
        System.out.println("AREA OF CIRCLE =" + 3.14*r*r );
        System.out.println("AREA OF CIRCLE="+(int)3.14*r*r); //explicit type comversion
        char a = 'A';
        int b = a; // implicit type conversion
        System.out.println("ASCII VALUE ="+ b);
        char  c = 'C';
        System.out.println( c+0);
        int q = 69;
        System.out.println("CHARACTER ="+(char)q);
    }
}
