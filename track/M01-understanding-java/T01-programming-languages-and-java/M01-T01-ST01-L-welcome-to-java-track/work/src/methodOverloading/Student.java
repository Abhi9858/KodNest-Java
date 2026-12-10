package methodOverloading;

public class Student {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(int a, double b) {
        return a + b;
    }

    double add(double a, int b) {
        return a + b;
    }

    double add(double a, double b, double c) {
        return a + b;
    }

    double add(int a, int b, double c) {
        return a + b;
    }

}
