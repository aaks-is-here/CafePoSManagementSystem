package dao;

import database.DBConnection;

import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReportDAO {

    // Summary: Total Sales
    public double getTotalSales(String condition) {

        double total = 0;

        String sql = "SELECT COALESCE(SUM(total_amount), 0) AS total " +
                "FROM orders WHERE status = 'Completed' " + condition;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {
            if (rs.next()) {
                total = rs.getDouble("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }


    // Summary: Total Orders
    public int getTotalOrders(String condition) {

        int total = 0;

        String sql = "SELECT COUNT(*) AS total " +
                "FROM orders WHERE status = 'Completed' " + condition;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {
            if (rs.next()) {
                total = rs.getInt("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }


    // Load report table
    public void loadReport(DefaultTableModel model, String condition) {

        model.setRowCount(0);

        String sql = "SELECT order_id, customer_name, order_date, total_amount, status " +
                "FROM orders " +
                "WHERE status = 'Completed' " + condition +
                " ORDER BY order_date DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("order_id"),
                        rs.getString("customer_name"),
                        rs.getTimestamp("order_date"),
                        rs.getDouble("total_amount"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}