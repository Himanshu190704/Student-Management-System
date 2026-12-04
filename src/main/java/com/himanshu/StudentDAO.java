package com.himanshu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public boolean addStudent(Student student) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO students (name, course) VALUES (?, ?);";
            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, student.getName());
                ps.setString(2, student.getCourse());
                int rows = ps.executeUpdate();
                return rows > 0;

            }
        } 
    }

   public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql1 = "SELECT * FROM students";

            try (PreparedStatement ps = con.prepareStatement(sql1);
                    ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Student student = new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("course"));

                    students.add(student);
                }
            }

        } 
        return students;

    }

    public Student getStudentById(int id) throws SQLException {

        try (Connection con = DBConnection.getConnection()) {
    
            String sql1 = "Select * FROM students WHERE id=?";
            try (PreparedStatement ps = con.prepareStatement(sql1)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {

                        Student student = new Student(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("course"));
                        return student;
                    } else {
                        return null;
                    }
                }

            }

        } 

    }

    public boolean updateStudent(Student student) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "UPDATE students SET name=?,course=? WHERE id=?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, student.getName());
                ps.setString(2, student.getCourse());
                ps.setInt(3, student.getId());
                int rows = ps.executeUpdate();
                return rows > 0;

            }
        } 

    }

    public boolean deleteStudent(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
           
            String sql1 = "DELETE FROM students WHERE id=?";
            try (PreparedStatement ps = con.prepareStatement(sql1)) {
                ps.setInt(1, id);
                int row = ps.executeUpdate();
                return row > 0;

            }
        }
    }

    public List<Student> getStudentsByName(String name) throws SQLException {

        List<Student> students = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM students WHERE name LIKE ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, "%" + name + "%");

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Student student = new Student(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("course"));

                        students.add(student);
                    }
                }

            }

        } 

        return students;
    }
}