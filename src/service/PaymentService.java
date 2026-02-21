package service;

import dao.PaymentDAO;
import model.Payment;

public class PaymentService {

    private PaymentDAO dao = new PaymentDAO();

    public void addPayment(int studentId, double amount, String date, String status) {
        dao.addPayment(new Payment(studentId,amount,date,status));
    }
}