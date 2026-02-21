package service;

import dao.StudentDAO;
import exception.ValidationException;
import model.Student;
import util.AppLogger;

public class StudentService {

    private StudentDAO dao = new StudentDAO();

    public void addStudent(String name, String address, String phone) {

        if(name == null || name.isEmpty())
            throw new ValidationException("Student name required");

        dao.addStudent(new Student(name,address,phone));
        AppLogger.info("Student added: " + name);
    }

    public void updateStudent(int id, String name, String address, String phone) {
        dao.updateStudent(id,name,address,phone);
        AppLogger.info("Student updated ID: " + id);
    }

    public void deleteStudent(int id) {
        dao.deleteStudent(id);
        AppLogger.info("Student deleted ID: " + id);
    }
}