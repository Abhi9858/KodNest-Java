public class pgmdemo1 {
    String name;
    int rollNumber;
    int mark1, mark2, mark3;

    pgmdemo1(String name, int rollNumber, int mark1, int mark2, int mark3) {

        this.name = name;
        this.rollNumber = rollNumber;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    void calculate() {
        int total = mark1 + mark2 + mark3;
        double average = total / 3.0;
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("RollNumber: " + rollNumber);
        calculate();
    }

}
