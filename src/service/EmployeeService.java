package service;

import dao.EmployeeDAO;
import model.Employee;

import java.util.List;

public class EmployeeService {

    private EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee e) {
        dao.add(e);
    }

    public List<Employee> getAll() {
        return dao.getAll();
    }

    public void delete(int id) {
        dao.delete(id);
    }
}

