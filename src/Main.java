//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import service.*;
public class Main {

    public static void main(String[] args) {

        StudentService ss = new StudentService();
        ss.addStudent("Pranali","Mumbai","9876543210");
        ss.updateStudent(1,"Pranali S","Pune","8888888888");

        AccountantService as = new AccountantService();
        as.addAccountant("Amit",50000,"amit","123");

        PaymentService ps = new PaymentService();
        ps.addPayment(1,15000,"2026-02-20","PAID");

        System.out.println("Operations completed successfully!");
    }
}