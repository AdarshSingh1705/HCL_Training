package com.adarsh.dao;

import com.adarsh.config.DatabaseConnection;
import com.adarsh.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentDAOImpl implements StudentDAO{

    private Student fromRow(ResultSet resultSet) throws SQLException {

        return new Student( resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getString("email"),
                            resultSet.getString("course"));
    }

    @Override
    public int add(Student student) throws SQLException {

        String sql = "INSERT INTO students(name, email, course) values(?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement preparedStatement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setString(3, student.getCourse());

            int rowsAffected = preparedStatement.executeUpdate();

            if(rowsAffected == 0){
                throw new SQLException("Student insertion failed!");
            }

            try(ResultSet keys = preparedStatement.getGeneratedKeys()){

                if(keys.next()){
                     return keys.getInt(1);
                }
            }
            throw new SQLException("Student inserted, but no ID returned");
        }
    }

    @Override
    public Optional<Student> findById(int id) throws SQLException{

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement preparedStatement = conn.prepareStatement("SELECT id, name, email, course FROM " +
                     "students Where id =?")){

            preparedStatement.setInt(1, id);

            try(ResultSet resultSet = preparedStatement.executeQuery()){
                return resultSet.next() ? Optional.of(fromRow(resultSet)) : Optional.empty();
            }
        }
    }

    @Override
    public List<Student> findAll() throws SQLException{

        List<Student> students = new ArrayList<>();

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement preparedStatement = conn.prepareStatement("SELECT id, name, email, course FROM students" +
                    " Order By id");
            ResultSet rs = preparedStatement.executeQuery()){

            while(rs.next()){
                students.add(fromRow(rs));
            }
        }
        return students;
    }

    @Override
    public boolean update(Student student) throws SQLException
    {
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("UPDATE students SET name = ?, email = ?, course = ? " +
                     "WHERE id = ?")){

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            ps.setInt(4, student.getId());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(int id) throws SQLException {
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("DELETE FROM students WHERE id = ?")){

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}
