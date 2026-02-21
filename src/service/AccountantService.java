package service;

import dao.AccountantDAO;
import model.Accountant;

public class AccountantService {

    private AccountantDAO dao = new AccountantDAO();

    public void addAccountant(String name, double salary, String username, String password) {
        dao.addAccountant(new Accountant(name,salary,username,password));
    }
}
