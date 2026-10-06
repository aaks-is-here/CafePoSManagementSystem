package dao;

import database.DBConnection;

import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class InventoryDAO {

    // Load all inventory items
    public void loadInventory(DefaultTableModel model) {

        model.setRowCount(0);

        String sql = "SELECT inventory_id, item_name, category, quantity, " +
                "unit, reorder_level, status " +
                "FROM inventory ORDER BY inventory_id DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("inventory_id"),
                        rs.getString("item_name"),
                        rs.getString("category"),
                        rs.getDouble("quantity"),
                        rs.getString("unit"),
                        rs.getDouble("reorder_level"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Add inventory item
    public void addInventory(
            String itemName,
            String category,
            double quantity,
            String unit,
            double reorderLevel,
            String status
    ) {

        String sql = "INSERT INTO inventory " +
                "(item_name, category, quantity, unit, reorder_level, status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, itemName);
            ps.setString(2, category);
            ps.setDouble(3, quantity);
            ps.setString(4, unit);
            ps.setDouble(5, reorderLevel);
            ps.setString(6, status);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Update inventory item
    public void updateInventory(
            int inventoryId,
            String itemName,
            String category,
            double quantity,
            String unit,
            double reorderLevel,
            String status
    ) {

        String sql = "UPDATE inventory SET " +
                "item_name = ?, " +
                "category = ?, " +
                "quantity = ?, " +
                "unit = ?, " +
                "reorder_level = ?, " +
                "status = ? " +
                "WHERE inventory_id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, itemName);
            ps.setString(2, category);
            ps.setDouble(3, quantity);
            ps.setString(4, unit);
            ps.setDouble(5, reorderLevel);
            ps.setString(6, status);
            ps.setInt(7, inventoryId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Delete inventory item
    public void deleteInventory(int inventoryId) {

        String sql = "DELETE FROM inventory WHERE inventory_id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, inventoryId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Search inventory
    public void searchInventory(
            DefaultTableModel model,
            String search
    ) {

        model.setRowCount(0);

        String sql = "SELECT inventory_id, item_name, category, quantity, " +
                "unit, reorder_level, status " +
                "FROM inventory " +
                "WHERE item_name LIKE ? OR category LIKE ? " +
                "ORDER BY inventory_id DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            String keyword = "%" + search + "%";

            ps.setString(1, keyword);
            ps.setString(2, keyword);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("inventory_id"),
                        rs.getString("item_name"),
                        rs.getString("category"),
                        rs.getDouble("quantity"),
                        rs.getString("unit"),
                        rs.getDouble("reorder_level"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}