package dao;

import config.DatabaseConnection;
import exception.DatabaseException;
import model.Payment;

import java.sql.*;

public class PaymentDAO {

    public boolean addPayment(Payment p) {
        try (Connection con = DatabaseConnection.getConnection()) {

            PreparedStatement ps =
                    con.prepareStatement(
                            "INSERT INTO payment(student_id,amount,payment_date,status) VALUES(?,?,?,?)");

            ps.setInt(1, p.getStudentId());
            ps.setDouble(2, p.getAmount());
            ps.setDate(3, Date.valueOf(p.getPaymentDate()));
            ps.setString(4, p.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            throw new DatabaseException("Error adding payment");
        }
    }
}
