import java.util.Scanner;

public class user {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter value of A :");
        int a = scan.nextInt();
        System.out.println("Enter value of B :");
        int b = scan.nextInt();

        int res = a + b;

        System.out.println("Addition of A and B is :" + res);

        scan.close();
    }

}
