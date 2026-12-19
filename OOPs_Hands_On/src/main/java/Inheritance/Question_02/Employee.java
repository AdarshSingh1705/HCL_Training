package Inheritance.Question_02;

public class Employee extends Person{

    private double annualSalary;
    private int yearOfJoining;
    private String nationalInsuranceNumber;

    public Employee(String name, double annualSalary, int yearOfJoining,
                    String nationalInsuranceNumber) {
        super(name);
        this.annualSalary = annualSalary;
        this.yearOfJoining = yearOfJoining;
        this.nationalInsuranceNumber = nationalInsuranceNumber;
    }

    public double getAnnualSalary(){
        return annualSalary;
    }

    public int getYearOfJoining(){
        return yearOfJoining;
    }

    public String getNationalInsuranceNumber(){
        return nationalInsuranceNumber;
    }

}
