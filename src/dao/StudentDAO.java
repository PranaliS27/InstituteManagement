package dao;

import config.DatabaseConnection;
import exception.DatabaseException;
import model.Student;

import java.sql.*;
import java.util.*;

public class StudentDAO {

    public boolean addStudent(Student s) {
        try (Connection con = DatabaseConnection.getConnection()) {

            PreparedStatement ps =
                    con.prepareStatement(
                            "INSERT INTO student(name,address,phone) VALUES(?,?,?)");

            ps.setString(1, s.getName());
            ps.setString(2, s.getAddress());
            ps.setString(3, s.getPhone());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            throw new DatabaseException("Error adding student");
        }
    }

    public boolean updateStudent(int id, String name, String address, String phone) {
        try (Connection con = DatabaseConnection.getConnection()) {

            PreparedStatement ps =
                    con.prepareStatement(
                            "UPDATE student SET name=?, address=?, phone=? WHERE student_id=?");

            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, phone);
            ps.setInt(4, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            throw new DatabaseException("Error updating student");
        }
    }

    public boolean deleteStudent(int id) {
        try (Connection con = DatabaseConnection.getConnection()) {

            PreparedStatement ps =
                    con.prepareStatement(
                            "DELETE FROM student WHERE student_id=?");

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            throw new DatabaseException("Error deleting student");
        }
    }

    public List<Student> getAllStudents() {

        List<Student> list = new ArrayList<>();

        try (Connection con = DatabaseConnection.getConnection()) {

            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM student");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student s = new Student(
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("phone")
                );
                s.setId(rs.getInt("student_id"));
                list.add(s);
            }

        } catch (Exception e) {
            throw new DatabaseException("Error fetching students");
        }

        return list;
    }
}
