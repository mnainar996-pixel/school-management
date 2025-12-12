package dao;

import db.DBConnection;
import model.Student;

import java.sql.*;

public class StudentDAO {

    public static void insertStudent(Student s) {
        String sql = "INSERT INTO students(name, grade, age) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, s.name);
            ps.setString(2, s.grade);
            ps.setInt(3, s.age);

            ps.executeUpdate();
            System.out.println("Inserted Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
