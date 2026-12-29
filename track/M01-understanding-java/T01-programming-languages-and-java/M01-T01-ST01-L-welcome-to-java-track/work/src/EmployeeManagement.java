public class EmployeeManagement {
    String name;
    long id;
    double salary;

    EmployeeManagement(String name, long id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Id: " + id);
        System.out.println("Salary: " + salary);
        calculateSalary();
    }

    void calculateSalary() {
        double annualSalary = salary * 12;
        System.out.println("Annual Salary: " + annualSalary);
    }

}
