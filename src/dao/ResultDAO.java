package dao;

import model.Result;
import util.DBConnection;
import java.sql.*;

public class ResultDAO {

    public boolean addResult(Result result) {

        String sql = "INSERT INTO results (roll_no, subject1, subject2, subject3, total, percentage, grade) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, result.getRollNo());
            ps.setInt(2, result.getSubject1());
            ps.setInt(3, result.getSubject2());
            ps.setInt(4, result.getSubject3());
            ps.setInt(5, result.getTotal());
            ps.setDouble(6, result.getPercentage());
            ps.setString(7, result.getGrade());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public Result getResultByRoll(int rollNo) {

        String sql = "SELECT * FROM results WHERE roll_no = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, rollNo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Result(
                        rollNo,
                        rs.getInt("subject1"),
                        rs.getInt("subject2"),
                        rs.getInt("subject3")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean deleteResult(int rollNo) {

        String sql = "DELETE FROM results WHERE roll_no = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, rollNo);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateResult(Result result) {

        String sql = "UPDATE results SET subject1=?, subject2=?, subject3=?, total=?, percentage=?, grade=? WHERE roll_no=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, result.getSubject1());
            ps.setInt(2, result.getSubject2());
            ps.setInt(3, result.getSubject3());
            ps.setInt(4, result.getTotal());
            ps.setDouble(5, result.getPercentage());
            ps.setString(6, result.getGrade());
            ps.setInt(7, result.getRollNo());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}