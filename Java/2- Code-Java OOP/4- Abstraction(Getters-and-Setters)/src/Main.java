//Abstraction means reducing complexity br hiding un-necessary details.
//Make fields as private and provide getters and setters to work with that data.
public class Main {
    public static void main(String[] args) {

        var employee = new Employee();
        employee.setBaseSalary(50_000);
        employee.setHourlyRate(10);
        int wage = employee.calculateWage(10);
        System.out.println(wage);
        System.out.println(employee.getBaseSalary());
        System.out.println(employee.getHourlyRate());
    }
}