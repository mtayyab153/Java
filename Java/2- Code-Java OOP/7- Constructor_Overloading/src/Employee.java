public class Employee {
    private int baseSalary;
    private int hourlyRate;

    public Employee(int baseSalary){
        //method-1
//        setBaseSalary(baseSalary);
//        setHourlyRate(0);

        //method-2
        this(baseSalary, 0);
    }
    public Employee(int baseSalary, int hourlyRate){
        setBaseSalary(baseSalary);
        setHourlyRate(hourlyRate);
    }
    public int calculateWage(int extraHours){
        return baseSalary + (extraHours * hourlyRate);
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
        if(hourlyRate < 0)
            throw new IllegalArgumentException("hourly rate can't be zero or negative.");
        this.hourlyRate = hourlyRate;
    }
    private int getHourlyRate(){
        return hourlyRate;
    }

}
