package RandomCoding;

public class Electricity {
    String name;
    int meterNumber;
    int unitsConsumed;

    void display(String name, int meterNumber, int unitsConsumed) {
        System.out.println("CUSTOMER NAME: " + name);
        System.out.println("METER NUMBER: " + meterNumber);
        System.out.println("TOTAL UNIT CONSUMED: " + unitsConsumed);
    }

}
