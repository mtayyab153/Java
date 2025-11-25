//Encapsulation means bundling data and methods that operate on that data into a single unit i.e Class.
public class Main {
    public static void main(String[] args) {

        var employee = new Employee();
        employee.baseSalary = 50_000;
        employee.hourlyRate = 20;
        int wage = employee.calculateWage(10);
        System.out.println(wage);
    }
}