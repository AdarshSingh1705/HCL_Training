package Inheritance.Question_03;

//A HighSchool application has Person (superclass) and Student (subclass).
//Create two new classes using inheritance:
//Teacher → add salary and subject (e.g., Computer Science, Chemistry, English)
// CollegeStudent → extend Student with year and major (e.g., Electrical Engineering, Communications)

public class HighSchoolApplication {
    public static void main(String[] args) {

        Teacher teacher = new Teacher(
                "Mr. Neeraj Khana", 38, 110000.00, "Computer Science");

        CollegeStudent collegeStudent = new CollegeStudent(
                "Adarsh Singh", 21, 20, 4, "Computer Science & Engineering");

        System.out.println("Teacher:");
        System.out.println("Name: " + teacher.getName());
        System.out.println("Age: " + teacher.getAge());
        System.out.println("Subject: " + teacher.getSubject());
        System.out.printf("Salary: $%.2f%n", teacher.getSalary());

        System.out.println();

        System.out.println("College student:");
        System.out.println("Name: " + collegeStudent.getName());
        System.out.println("Age: " + collegeStudent.getAge());
        System.out.println("Student ID: " + collegeStudent.getStudentId());
        System.out.println("Year: " + collegeStudent.getYear());
        System.out.println("Major: " + collegeStudent.getMajor());

    }
}
