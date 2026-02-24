package loops;

import java.util.Scanner;

public class composite {

    static void main() {

        int n;
        Scanner in = new Scanner(System.in);
        boolean flag = true;
        System.out.print("ENTER NUMBER :  ");
        n = in.nextInt();
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                flag = false;
                System.out.println("COMPOSITE NUMBER");
                break;


            }
        }
            if (flag == true) {
                System.out.println("NUMBER IS PRIME");
            }


            // composite numbers have more than two factorials each n has factorial 1 and n itself
        }
    }

