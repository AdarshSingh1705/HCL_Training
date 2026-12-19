package Inheritance.Question_03;

public class Teacher extends Person{

    private double salary;
    private String subject;

    public Teacher(String name, int age, double salary, String subject){
        super(name, age);
        this.salary = salary;
        this.subject = subject;
    }

    public double getSalary(){
        return salary;
    }

    public String getSubject() {
        return subject;
    }
}
