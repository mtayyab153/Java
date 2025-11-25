public class Main {
    public static void main(String[] args) {

//        var employee = new Employee(50_000, 10);
        var employee = new Employee(50_000);
        int wage = employee.calculateWage(10);
        System.out.println(wage);
    }
}