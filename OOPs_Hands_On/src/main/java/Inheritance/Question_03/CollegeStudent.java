package Inheritance.Question_03;

public class CollegeStudent extends Student {

    private int year;
    private String major;

    public CollegeStudent(String name, int age, int studentId, int year, String major){
        super(name, age, studentId);
        this.year = year;
        this.major = major;
    }

    public int getYear(){
        return year;
    }

    public String getMajor(){
        return major;
    }

}
