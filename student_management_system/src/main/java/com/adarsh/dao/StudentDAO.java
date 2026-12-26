package com.adarsh.dao;

import com.adarsh.model.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface StudentDAO {

    int add(Student student) throws SQLException;

    Optional<Student> findById(int id) throws SQLException;

    List<Student> findAll() throws SQLException;

    boolean update(Student student) throws SQLException;

    boolean delete(int id) throws SQLException;
}
