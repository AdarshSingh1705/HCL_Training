package com.adarsh.service;

import com.adarsh.dao.StudentDAO;
import com.adarsh.exception.StudentNotFoundException;
import com.adarsh.model.Student;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.SQLException;
import java.util.List;
import java.util.regex.Pattern;


public class StudentService {

    private static final Logger log = LogManager.getLogger(StudentService.class);
    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    private final StudentDAO dao;

    public StudentService(StudentDAO dao){
        this.dao = dao;
    }

    public int addStudent(String name, String email, String course) throws SQLException{
        Student student = validated(0, name, email, course);

        int id = dao.add(student);
        log.info("Student added Id = {}", id);
        return id;
    }

    public Student getStudent(int id) throws SQLException{
        requirePositiveId(id);
        return dao.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public List<Student> getAllStudent() throws SQLException{
        return dao.findAll();
    }

    public void updateStudent(int id, String name, String email, String course) throws SQLException{

        requirePositiveId(id);
        Student student = validated(id, name, email, course);

        if(!dao.update(student)) throw new StudentNotFoundException(id);

        log.info("Student updated id = {}", id);
    }

    public void deleteStudent(int id) throws SQLException{
        requirePositiveId(id);

        if(!dao.delete(id)) throw new StudentNotFoundException(id);
        log.info("Student deleted id = {}", id);
    }

    private Student validated(int id, String name, String email, String course){

        if(name == null || name.isBlank() || name.trim().length() > 100)
            throw  new IllegalArgumentException("Name must be 1-100 characters");

        if(email == null || email.length() > 100 || !EMAIL.matcher(email.trim()).matches())
            throw new IllegalArgumentException("Enter a valid email address (max 150 characters)");

        if(course == null || course.isBlank() || course.trim().length() > 100)
            throw new IllegalArgumentException("Course must be 1-100 characters");

        return new Student(id, name.trim(), email.trim(), course.trim());
    }

    private void requirePositiveId(int id){
        if(id <= 0) throw  new IllegalArgumentException("Student Id must be positive!");
    }

}
