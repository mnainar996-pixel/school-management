package app;

import dao.StudentDAO;
import model.Student;

public class Main {
    public static void main(String[] args) {
        Student s = new Student("Jasmine", "10", 15);
        StudentDAO.insertStudent(s);
    }
}
