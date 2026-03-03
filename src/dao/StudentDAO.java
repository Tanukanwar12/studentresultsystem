package dao;

import model.Student;
import util.DBConnection;
import java.sql.*;

public class StudentDAO {

    public boolean addStudent(Student student) {

        String sql = "INSERT INTO students (roll_no, name, class, section) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, student.getRollNo());
            ps.setString(2, student.getName());
            ps.setString(3, student.getStudentClass());
            ps.setString(4, student.getSection());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
