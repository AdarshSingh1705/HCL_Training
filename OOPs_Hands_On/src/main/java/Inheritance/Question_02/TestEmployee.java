package Inheritance.Question_02;

// Create a class Person with a member variable name.
// Create a class Employee that inherits Person.
// Add data members: annual salary (double), year of joining, and national insurance number (String).
// Include constructors and accessor methods.
// Create a class TestEmployee with main() method to test the functionality.

public class TestEmployee {

    public static void main(String[] args) {

        Employee emp = new Employee("Adarsh",
                1000000.00, 2026, "IND2024");

        System.out.println("Name: " + emp.getName());
        System.out.println("Annual salary: " + emp.getAnnualSalary());
        System.out.println("Year of joining: " + emp.getYearOfJoining());
        System.out.println("National insurance number: " + emp.getNationalInsuranceNumber());

    }

}
