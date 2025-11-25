public class Employee {
    private int baseSalary;
    private int hourlyRate;

    private static int noOfEmployees;
    public Employee(int baseSalary, int hourlyRate){
        setBaseSalary(baseSalary);
        setHourlyRate(hourlyRate);
        noOfEmployees++;
    }
    public void printNumberOfEmployees(){
        System.out.println("Total Employees: " + noOfEmployees);
    }
    public int calculateWage(int extraHours){
        return baseSalary + (extraHours * hourlyRate);
    }
    public int calculateWage(){
        return calculateWage(0);
    }
    private void setBaseSalary(int baseSalary){
        if(baseSalary <= 0)
            throw new IllegalArgumentException("Salary Cannot be zero or negative.");
        this.baseSalary = baseSalary;
    }
    private int getBaseSalary(){
        return baseSalary;
    }
    private void setHourlyRate(int hourlyRate){
        if(hourlyRate <= 0)
            throw new IllegalArgumentException("hourly rate can't be zero or negative.");
        this.hourlyRate = hourlyRate;
    }
    private int getHourlyRate(){
        return hourlyRate;
    }

}
