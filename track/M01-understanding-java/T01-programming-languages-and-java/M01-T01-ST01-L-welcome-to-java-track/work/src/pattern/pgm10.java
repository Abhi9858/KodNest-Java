package pattern;

public class pgm10 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 * (5 - i + 1); j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

    }

}
// tables patten 5*1=5 , 5*2=10, 5*3=15, 5*4=20, 5*5=25