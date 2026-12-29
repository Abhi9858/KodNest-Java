
package Arrays;

import java.util.Scanner;

public class pgm1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a[] = new int[5];
        System.out.println(a.length);
        System.out.println("Enter the Marks:");

        for (int i = 0; i <= a.length - 1; i++) {
            a[i] = scan.nextInt();
        }
        System.out.println("Marks Are:");

        for (int i = 0; i <= a.length - 1; i++) {
            System.out.println(a[i]);
        }
        scan.close();
    }
}
