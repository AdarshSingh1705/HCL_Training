package com.adarsh.controller;

import com.adarsh.exception.StudentNotFoundException;
import com.adarsh.model.Student;
import com.adarsh.service.StudentService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import java.util.Scanner;

public class MenuController {

    private static final Logger log = LogManager.getLogger(MenuController.class);
    private final Scanner scanner = new Scanner(System.in);
    private final StudentService studentService;

    public MenuController(StudentService studentService){
        this.studentService = studentService;
    }

    public void start(){
        while(true){
            System.out.println("\n================== Student Management =============");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Find student By Id");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");

            try{
                switch (read("Choose: ")){
                    case "1" -> add();
                    case "2" -> viewAll();
                    case "3" -> find();
                    case "4" -> update();
                    case "5" -> delete();
                    case "0" -> {
                        System.out.println("GoodBye! ");
                        return;
                    }
                    default -> System.out.println("Invalid Menu Option! ");
                }
            }
            catch (StudentNotFoundException | IllegalArgumentException e){

                System.out.println("Error : " + e.getMessage());
                log.warn("Rejected operation: {}", e.getMessage());
            }
            catch (SQLIntegrityConstraintViolationException e ){

                System.out.println("Database constraint failed. The email may already exist.");
                log.warn("Constraint violation: {}", e.getMessage());
            }
            catch (SQLException e){

                System.out.println("Database error. Check the log file.");
                log.error("Database Operation failed ", e);
            }
        }
    }

    private void add() throws SQLException {
        String name = read("Name: ");
        String email = read("Email: ");
        String course = read("Course: ");
        int id = studentService.addStudent(name,email, course);
        System.out.println("Student Added Successfully. ID:" + id);
    }

    private void viewAll() throws SQLException{
        List<Student> students = studentService.getAllStudent();

        if(students.isEmpty()){
            System.out.println("No Student found!");
        }
        else{
            students.forEach(System.out::println);
        }
    }

    private void find()throws SQLException{
        System.out.println(studentService.getStudent(readId()));
    }

    private void update() throws SQLException{
        int id = readId();
        Student oldStudent = studentService.getStudent(id);
        System.out.println("Existing: " + oldStudent);
        System.out.println("Enter new Values: ");

        studentService.updateStudent(id, read("Name: "), read("Email: "), read("Course: "));
        System.out.println("Student updated successfully!");
    }

    private void delete()throws SQLException{
        int id = readId();
        System.out.println("Deleting: " + studentService.getStudent(id));

        if(read("Confirm delete (yes/no): ").equalsIgnoreCase("yes")){
            studentService.deleteStudent(id);
            System.out.println("Student Deleted Successfully!");
        }else{
            System.out.println("Deletion cancelled!");
        }
    }

    private int readId(){
        try{
            return Integer.parseInt(read("Student ID:"));
        }catch (NumberFormatException e){
            throw new IllegalArgumentException("Enter a Valid integer ID!");
        }
    }

    private String read(String input){
        System.out.println(input);
        if(!scanner.hasNextLine()){
            System.out.println("Input closed");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

}
