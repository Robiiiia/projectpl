package dao;

import database.DBConnection;
import model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public EmployeeDAO() {
        createTable();
    }

    private void createTable() {
        try (Connection conn = DBConnection.connect();
             Statement st = conn.createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS employees (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT, email TEXT, position TEXT," +
                    "salary REAL, score INTEGER)");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void add(Employee e) {
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO employees(name,email,position,salary,score) VALUES(?,?,?,?,?)")) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getPosition());
            ps.setDouble(4, e.getSalary());
            ps.setInt(5, e.getScore());

            ps.executeUpdate();
        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }

    public List<Employee> getAll() {
        List<Employee> list = new ArrayList<>();

        try (Connection conn = DBConnection.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM employees")) {

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("position"),
                        rs.getDouble("salary"),
                        rs.getInt("score")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void delete(int id) {
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM employees WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
