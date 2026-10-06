package dao;

import database.DBConnection;

import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // =========================================================
    // LOAD ALL USERS
    // =========================================================

    public void loadUsers(DefaultTableModel model) {

        model.setRowCount(0);

        String sql =
                "SELECT id, username, full_name, email, role, status " +
                        "FROM users " +
                        "ORDER BY id DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // =========================================================
    // LOAD PENDING USERS ONLY
    // =========================================================

    public void loadPendingUsers(DefaultTableModel model) {

        model.setRowCount(0);

        String sql =
                "SELECT id, username, full_name, email, role, status " +
                        "FROM users " +
                        "WHERE status = 'Pending' " +
                        "ORDER BY id DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // =========================================================
    // APPROVE USER
    // =========================================================

    public boolean approveUser(int userId) {

        String sql =
                "UPDATE users SET status = 'Approved' " +
                        "WHERE id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // =========================================================
    // REJECT USER
    // =========================================================

    public boolean rejectUser(int userId) {

        String sql =
                "UPDATE users SET status = 'Rejected' " +
                        "WHERE id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // =========================================================
    // SEARCH USERS
    // =========================================================

    public void searchUsers(
            DefaultTableModel model,
            String search
    ) {

        model.setRowCount(0);

        String sql =
                "SELECT id, username, full_name, email, role, status " +
                        "FROM users " +
                        "WHERE username LIKE ? " +
                        "OR full_name LIKE ? " +
                        "OR email LIKE ? " +
                        "OR role LIKE ? " +
                        "OR status LIKE ? " +
                        "ORDER BY id DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            String keyword = "%" + search + "%";

            ps.setString(1, keyword);
            ps.setString(2, keyword);
            ps.setString(3, keyword);
            ps.setString(4, keyword);
            ps.setString(5, keyword);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================================================
// GET USER DETAILS FOR EMAIL
// =========================================================

    public String[] getUserDetails(int userId) {

        String sql =
                "SELECT username, full_name, email " +
                        "FROM users " +
                        "WHERE id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new String[]{
                        rs.getString("username"),
                        rs.getString("full_name"),
                        rs.getString("email")
                };
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    // =========================================================
    // DELETE USER
    // =========================================================

    public boolean deleteUser(int userId) {

        String sql =
                "DELETE FROM users WHERE id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}