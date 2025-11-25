
//what if our employees does not work for extra hours so we need the different implementation of the same
//method i.e calculateWage
public class Main {
    public static void main(String[] args) {

        var employee = new Employee(50_000, 10);
//        int wage = employee.calculateWage(10);
        int wage = employee.calculateWage();
        System.out.println(wage);
    }
}