package methodOverloading;

public class CalApp {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1.add(10, 10));
        System.out.println(s1.add(10.2, 2.5, 7.7));
    }

}
