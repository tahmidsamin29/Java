package Problem8;

abstract class Employee{
    public String name;
    public int id;
    public String department;

    abstract public void calculatePay();
}

class FullTimeEmployee extends Employee{
    public double fixedSalary;

    public void calculatePay(){
        System.out.println(fixedSalary);
    }
}

class PartTimeEmployee extends Employee{
    public double hourlyRate;
    public int hoursWorked;
    
    public void calculatePay() {
       System.out.println(hourlyRate*hoursWorked);
    }

    
}

class ContractEmployee extends Employee{
    public String projectName;
    public double contractAmount;

     public void calculatePay() {
       System.out.println(contractAmount);
    }

}

public class Problem8a {
    public static void main(String[] args) {
        
    }
}
