package dao;

import config.DatabaseConnection;
import exception.DatabaseException;
import model.Accountant;

import java.sql.*;

public class AccountantDAO {

    public boolean addAccountant(Accountant a) {
        try (Connection con = DatabaseConnection.getConnection()) {

            PreparedStatement ps =
                    con.prepareStatement(
                            "INSERT INTO accountant(name,salary,username,password) VALUES(?,?,?,?)");

            ps.setString(1, a.getName());
            ps.setDouble(2, a.getSalary());
            ps.setString(3, a.getUsername());
            ps.setString(4, a.getPassword());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            throw new DatabaseException("Error adding accountant");
        }
    }
}
