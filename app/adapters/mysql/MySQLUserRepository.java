package app.adapters.mysql;

import app.core.User;
import app.core.repositories.UserRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySQLUserRepository implements UserRepository {

    private Connection conn;

    public MySQLUserRepository(Connection conn) {
        this.conn = conn;
    }

    @Override
    public User save(User user) {
        String sql = "INSERT INTO users (id_number, name, borrow_limit) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, user.getIdNumber());
            stmt.setString(2, user.getName());
            stmt.setInt(3, user.getBorrowLimit());
            stmt.executeUpdate();
            return user;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public User findById(String idNumber) {
        String sql = "SELECT * FROM users WHERE id_number = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, idNumber);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getString("name"),
                    rs.getString("id_number"),
                    rs.getInt("borrow_limit")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                users.add(new User(
                    rs.getString("name"),
                    rs.getString("id_number"),
                    rs.getInt("borrow_limit")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }

    @Override
    public boolean delete(String idNumber) {
        String sql = "DELETE FROM users WHERE id_number = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, idNumber);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(String idNumber, User updatedUser) {
        String sql = "UPDATE users SET name = ?, id_number = ?, borrow_limit = ? WHERE id_number = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, updatedUser.getName());
            stmt.setString(2, updatedUser.getIdNumber());
            stmt.setInt(3, updatedUser.getBorrowLimit());
            stmt.setString(4, idNumber);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
