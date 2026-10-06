package dao;

import database.DBConnection;

import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO {

    // Load all employees
    public void loadEmployees(DefaultTableModel model) {

        model.setRowCount(0);

        String sql =
                "SELECT employee_id, employee_name, phone, email, role, address " +
                        "FROM employees ORDER BY employee_id DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getString("address")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Add employee
    public void addEmployee(
            String name,
            String phone,
            String email,
            String role,
            String address
    ) {

        String sql =
                "INSERT INTO employees " +
                        "(employee_name, phone, email, role, address) " +
                        "VALUES (?, ?, ?, ?, ?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.setString(4, role);
            ps.setString(5, address);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Update employee
    public void updateEmployee(
            int employeeId,
            String name,
            String phone,
            String email,
            String role,
            String address
    ) {

        String sql =
                "UPDATE employees SET " +
                        "employee_name = ?, " +
                        "phone = ?, " +
                        "email = ?, " +
                        "role = ?, " +
                        "address = ? " +
                        "WHERE employee_id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.setString(4, role);
            ps.setString(5, address);
            ps.setInt(6, employeeId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Delete employee
    public void deleteEmployee(int employeeId) {

        String sql =
                "DELETE FROM employees WHERE employee_id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, employeeId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Search employee
    public void searchEmployees(
            DefaultTableModel model,
            String search
    ) {

        model.setRowCount(0);

        String sql =
                "SELECT employee_id, employee_name, phone, email, role, address " +
                        "FROM employees " +
                        "WHERE employee_name LIKE ? " +
                        "OR phone LIKE ? " +
                        "OR email LIKE ? " +
                        "OR role LIKE ? " +
                        "ORDER BY employee_id DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            String keyword = "%" + search + "%";

            ps.setString(1, keyword);
            ps.setString(2, keyword);
            ps.setString(3, keyword);
            ps.setString(4, keyword);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getString("address")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}