package RandomCoding;

public class Bank {
    String name;
    long accountNumber;
    int balance;

    void display(String name, long accountNumber, int balance) {
        System.out.println("HolderName: " + name);
        System.out.println("AccountNumber:" + accountNumber);
        System.out.println("Balance Of holder: " + balance);
    }

}
