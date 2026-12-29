
package Arrays;

import java.util.Scanner;

public class pgm2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a[] = new int[5];

        System.out.println("Enter the Marks:");

        for (int i = 0; i <= a.length - 1; i++) {
            a[i] = scan.nextInt();
        }
        System.out.println("Marks Are:");

        for (int i = 0; i <= a.length - 1; i++) {
            System.out.println(a[i]);
        }

        int sum = 0;
        for (int i = 0; i <= a.length - 1; i++) {
            sum = sum + a[i];
        }
        System.out.println("Sum is = " + sum);
    }

}
