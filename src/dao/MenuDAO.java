package dao;

import database.DBConnection;
import model.MenuItem;
import javax.swing.JOptionPane;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class MenuDAO {

    Connection con;

    // Add Menu Item
    public boolean addMenuItem(MenuItem item) {

        try {

            con = DBConnection.getConnection();

            String sql = "INSERT INTO menu_items(item_name, category, price, status) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, item.getItemName());
            ps.setString(2, item.getCategory());
            ps.setDouble(3, item.getPrice());
            ps.setString(4, item.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Update Menu Item
    public boolean updateMenuItem(MenuItem item) {

        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = DBConnection.getConnection();

            String sql = "UPDATE menu_items SET item_name=?, category=?, price=?, status=? WHERE id=?";

            ps = con.prepareStatement(sql);

            ps.setString(1, item.getItemName());
            ps.setString(2, item.getCategory());
            ps.setDouble(3, item.getPrice());
            ps.setString(4, item.getStatus());
            ps.setInt(5, item.getId());

            System.out.println("Updating ID = " + item.getId());
            System.out.println("Updating Name = " + item.getItemName());
            System.out.println("Updating Price = " + item.getPrice());

            int rows = ps.executeUpdate();

            System.out.println("Rows Updated = " + rows);

            return rows > 0;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;

        } finally {

            try {
                if (ps != null)
                    ps.close();
            } catch (Exception e) {}

            try {
                if (con != null)
                    con.close();
            } catch (Exception e) {}

        }
    }

    // Delete Menu Item
    public boolean deleteMenuItem(int id) {

        try {

            con = DBConnection.getConnection();

            // Check if this menu item is already used in orders
            String checkSql =
                    "SELECT COUNT(*) FROM order_items WHERE menu_id=?";

            PreparedStatement checkPs =
                    con.prepareStatement(checkSql);

            checkPs.setInt(1, id);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next() && rs.getInt(1) > 0) {

                // Already used in previous orders
                String updateSql =
                        "UPDATE menu_items SET status='Unavailable' WHERE id=?";

                PreparedStatement updatePs =
                        con.prepareStatement(updateSql);

                updatePs.setInt(1, id);

                return updatePs.executeUpdate() > 0;
            }

            // Never used in any order → safe to permanently delete
            String deleteSql =
                    "DELETE FROM menu_items WHERE id=?";

            PreparedStatement deletePs =
                    con.prepareStatement(deleteSql);

            deletePs.setInt(1, id);

            return deletePs.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // Load JTable
    public void loadMenuItems(DefaultTableModel model) {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM menu_items");

            model.setRowCount(0);

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("item_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getString("status")
                });

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search Menu Items
    public void searchMenuItems(String keyword, DefaultTableModel model) {

        try {

            con = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM menu_items " +
                            "WHERE item_name LIKE ? " +
                            "OR category LIKE ? " +
                            "OR status LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            String key = "%" + keyword + "%";

            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);
            ResultSet rs = ps.executeQuery();

            model.setRowCount(0);

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("item_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getString("status")
                });

            }

        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Database Error:\n" + e.getMessage()
            );
        }
    }

    // Get Available Menu Items for Cashier
    public java.util.List<MenuItem> getAvailableMenuItems() {

        java.util.List<MenuItem> items = new java.util.ArrayList<>();

        String sql = "SELECT id, item_name, category, price, status " +
                "FROM menu_items " +
                "WHERE status = 'Available' " +
                "ORDER BY category, item_name";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                MenuItem item = new MenuItem(
                        rs.getInt("id"),
                        rs.getString("item_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getString("status")
                );

                items.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return items;
    }
}