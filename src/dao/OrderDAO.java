package dao;

import database.DBConnection;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class OrderDAO {

    // =========================================================
    // LOAD ALL ORDERS
    // =========================================================

    public void loadOrders(DefaultTableModel model) {

        String sql =
                "SELECT order_id, customer_name, order_date, total_amount, status " +
                        "FROM orders " +
                        "ORDER BY order_id DESC";

        model.setRowCount(0);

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

        } catch (SQLException e) {

            e.printStackTrace();

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Error loading orders:\n" + e.getMessage(),
                    "Database Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }


// =========================================================
// SEARCH ORDERS WITH STATUS FILTER
// =========================================================

    public void searchOrders(
            DefaultTableModel model,
            String keyword,
            String status) {

        model.setRowCount(0);

        String sql =
                "SELECT order_id, customer_name, order_date, total_amount, status " +
                        "FROM orders " +
                        "WHERE (CAST(order_id AS CHAR) LIKE ? " +
                        "OR customer_name LIKE ?) " +
                        "AND (? = 'All' OR status = ?) " +
                        "ORDER BY order_id DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            String key = "%" + keyword + "%";

            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, status);
            ps.setString(4, status);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    model.addRow(new Object[]{
                            rs.getInt("order_id"),
                            rs.getString("customer_name"),
                            rs.getTimestamp("order_date"),
                            rs.getDouble("total_amount"),
                            rs.getString("status")
                    });
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Error searching orders:\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // UPDATE ORDER STATUS
    // =========================================================

    public boolean updateOrderStatus(
            int orderId,
            String status) {

        String sql =
                "UPDATE orders SET status = ? WHERE order_id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, status);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Error updating order status:\n" + e.getMessage(),
                    "Database Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );

            return false;
        }
    }


    // =========================================================
    // LOAD ORDER ITEMS
    // =========================================================

    public void loadOrderItems(
            DefaultTableModel model,
            int orderId) {

        model.setRowCount(0);

        String sql =
                "SELECT menu_id, quantity, price, subtotal " +
                        "FROM order_items " +
                        "WHERE order_id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    model.addRow(new Object[]{
                            rs.getInt("menu_id"),
                            rs.getInt("quantity"),
                            rs.getDouble("price"),
                            rs.getDouble("subtotal")
                    });
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Error loading order items:\n" + e.getMessage(),
                    "Database Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
// PLACE ORDER
// =========================================================

    public boolean placeOrder(
            String customerName,
            double subtotal,
            double discount,
            double vat,
            double total,
            DefaultTableModel cartModel) {

        Connection con = null;

        try {

            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // ================================================
            // INSERT ORDER
            // ================================================

            String orderSQL =
                    "INSERT INTO orders " +
                            "(customer_name, order_date, total_amount, status) " +
                            "VALUES (?, NOW(), ?, ?)";

            PreparedStatement orderPS =
                    con.prepareStatement(
                            orderSQL,
                            Statement.RETURN_GENERATED_KEYS
                    );

            orderPS.setString(1, customerName);
            orderPS.setDouble(2, total);
            orderPS.setString(3, "Pending");

            orderPS.executeUpdate();

            // ================================================
            // GET ORDER ID
            // ================================================

            ResultSet keys =
                    orderPS.getGeneratedKeys();

            int orderId = 0;

            if (keys.next()) {
                orderId = keys.getInt(1);
            }

            // ================================================
            // INSERT ORDER ITEMS
            // ================================================

            String itemSQL =
                    "INSERT INTO order_items " +
                            "(order_id, menu_id, quantity, price, subtotal) " +
                            "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement itemPS =
                    con.prepareStatement(itemSQL);

            for (int i = 0;
                 i < cartModel.getRowCount();
                 i++) {

                int menuId =
                        Integer.parseInt(
                                cartModel
                                        .getValueAt(i, 0)
                                        .toString()
                        );

                int quantity =
                        Integer.parseInt(
                                cartModel
                                        .getValueAt(i, 2)
                                        .toString()
                        );

                double price =
                        Double.parseDouble(
                                cartModel
                                        .getValueAt(i, 3)
                                        .toString()
                                        .replace("Rs.", "")
                                        .trim()
                        );

                double itemSubtotal =
                        Double.parseDouble(
                                cartModel
                                        .getValueAt(i, 4)
                                        .toString()
                                        .replace("Rs.", "")
                                        .trim()
                        );

                itemPS.setInt(1, orderId);
                itemPS.setInt(2, menuId);
                itemPS.setInt(3, quantity);
                itemPS.setDouble(4, price);
                itemPS.setDouble(5, itemSubtotal);

                itemPS.addBatch();
            }

            itemPS.executeBatch();

            // ================================================
            // SAVE
            // ================================================

            con.commit();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (Exception ignored) {
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Error placing order:\n" + e.getMessage(),
                    "Order Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return false;

        } finally {

            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (Exception ignored) {
            }
        }
    }

}