import java.util.Scanner;

public class user3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter your Age:");
        int age = scan.nextInt();
        System.out.println("Your Age is :" + age);

        System.out.println("Enter your height:");
        float height = scan.nextFloat();
        System.out.println("Your Height is :" + height);

        scan.nextLine();

        System.out.println("Enter your Name:");
        String name = scan.nextLine();
        System.out.println("Your Name  is :" + name);

        scan.close();

    }

}
