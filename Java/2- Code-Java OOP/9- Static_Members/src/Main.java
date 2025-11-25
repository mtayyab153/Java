
//what if our employees does not work for extra hours so we need the different implementation of the same
//method i.e calculateWage
public class Main {
    public static void main(String[] args) {

        var employee = new Employee(50_000, 10);
        int wage = employee.calculateWage(10);
        System.out.println(wage);
        employee.printNumberOfEmployees();

        var employee2 = new Employee(60_000, 20);
        var employee3 = new Employee(70_000, 30);
        var employee4 = new Employee(80_000, 40);

        employee.printNumberOfEmployees();
    }
}