package dao;

import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDAO {

    // =========================================================
    // LOGIN VALIDATION
    // =========================================================

    public boolean validateLogin(String username, String password, String role) {

        String sql =
                "SELECT * FROM users " +
                        "WHERE username=? AND password=? AND role=? AND status='Approved'";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    // =========================================================
    // RESET PASSWORD
    // =========================================================

    public boolean resetPassword(
            String username,
            String currentPassword,
            String newPassword,
            String role
    ) {

        // First verify username + current password + role
        String checkSql =
                "SELECT * FROM users WHERE username=? AND password=? AND role=?";

        // If verified, update password
        String updateSql =
                "UPDATE users SET password=? WHERE username=? AND role=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement checkPs = con.prepareStatement(checkSql)
        ) {

            // Check current password
            checkPs.setString(1, username);
            checkPs.setString(2, currentPassword);
            checkPs.setString(3, role);

            ResultSet rs = checkPs.executeQuery();

            // Current password is incorrect
            if (!rs.next()) {
                return false;
            }

            // Current password is correct
            try (
                    PreparedStatement updatePs =
                            con.prepareStatement(updateSql)
            ) {

                updatePs.setString(1, newPassword);
                updatePs.setString(2, username);
                updatePs.setString(3, role);

                int rowsUpdated = updatePs.executeUpdate();

                return rowsUpdated > 0;
            }

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}