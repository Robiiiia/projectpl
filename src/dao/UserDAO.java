package dao;

import database.DBConnection;
import model.User;

import java.sql.*;

public class UserDAO {

    public UserDAO() {
        createTable();
    }

    private void createTable() {
        try (Connection conn = DBConnection.connect();
             Statement st = conn.createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "username TEXT PRIMARY KEY," +
                    "password TEXT," +
                    "role TEXT)");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void add(User user) {
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO users VALUES(?,?,?)")) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRole());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public User find(String username, String password) {
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM users WHERE username=? AND password=?")) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean isEmpty() {
        try (Connection conn = DBConnection.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM users")) {

            return rs.getInt(1) == 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }
}
