package ui;

import components.RoundedButton;
import components.RoundedTextField;
import dao.InventoryDAO;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class InventoryManagement extends JPanel {

    private RoundedTextField txtSearch;
    private RoundedTextField txtItemName;
    private RoundedTextField txtQuantity;
    private RoundedTextField txtUnit;
    private RoundedTextField txtReorderLevel;

    private JComboBox<String> cmbCategory;
    private JComboBox<String> cmbStatus;

    private RoundedButton btnAdd;
    private RoundedButton btnUpdate;
    private RoundedButton btnDelete;
    private RoundedButton btnClear;
    private RoundedButton btnSearch;
    private RoundedButton btnRefresh;

    private JTable table;
    private DefaultTableModel model;

    private InventoryDAO dao = new InventoryDAO();

    private int selectedInventoryId = -1;

    private final Color BACKGROUND =
            new Color(245, 245, 245);

    private final Color TEXT =
            new Color(45, 45, 45);


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public InventoryManagement() {

        /*
         * IMPORTANT:
         * No setLayout(null)
         *
         * BorderLayout makes the whole page responsive.
         */
        setLayout(new BorderLayout());

        setBackground(BACKGROUND);

        initializeComponents();

        dao.loadInventory(model);
    }


    // =========================================================
    // INITIALIZE COMPONENTS
    // =========================================================

    private void initializeComponents() {

        // =====================================================
        // MAIN PANEL
        // =====================================================

        JPanel mainPanel =
                new JPanel(new BorderLayout(0, 18));

        mainPanel.setBackground(BACKGROUND);

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        25,
                        30,
                        25,
                        30
                )
        );


        // =====================================================
        // TITLE
        // =====================================================

        JLabel title =
                new JLabel("Inventory Management");

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        title.setForeground(TEXT);

        mainPanel.add(
                title,
                BorderLayout.NORTH
        );


        // =====================================================
        // CONTENT PANEL
        // =====================================================

        JPanel contentPanel =
                new JPanel(new BorderLayout(0, 15));

        contentPanel.setBackground(
                BACKGROUND
        );


        // =====================================================
        // TOP SECTION
        // =====================================================

        JPanel topPanel =
                new JPanel();

        topPanel.setLayout(
                new BoxLayout(
                        topPanel,
                        BoxLayout.Y_AXIS
                )
        );

        topPanel.setBackground(
                BACKGROUND
        );


        // =====================================================
        // SEARCH PANEL
        // =====================================================

        JPanel searchPanel =
                new JPanel(
                        new GridBagLayout()
                );

        searchPanel.setBackground(
                BACKGROUND
        );


        GridBagConstraints searchGbc =
                new GridBagConstraints();

        searchGbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        15
                );

        searchGbc.fill =
                GridBagConstraints.HORIZONTAL;

        searchGbc.anchor =
                GridBagConstraints.WEST;


        // Search label
        JLabel lblSearch =
                new JLabel("Search");

        lblSearch.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );


        // Search field
        txtSearch =
                new RoundedTextField(20);

        txtSearch.setPreferredSize(
                new Dimension(
                        320,
                        42
                )
        );


        JPanel searchFieldPanel =
                new JPanel(
                        new BorderLayout(0, 7)
                );

        searchFieldPanel.setBackground(
                BACKGROUND
        );

        searchFieldPanel.add(
                lblSearch,
                BorderLayout.NORTH
        );

        searchFieldPanel.add(
                txtSearch,
                BorderLayout.CENTER
        );


        searchGbc.gridx = 0;
        searchGbc.gridy = 0;

        searchGbc.weightx = 1.0;

        searchPanel.add(
                searchFieldPanel,
                searchGbc
        );


        // Search button
        btnSearch =
                new RoundedButton("SEARCH");

        btnSearch.setPreferredSize(
                new Dimension(
                        140,
                        42
                )
        );


        searchGbc.gridx = 1;

        searchGbc.weightx = 0;

        searchPanel.add(
                btnSearch,
                searchGbc
        );


        // Refresh button
        btnRefresh =
                new RoundedButton("REFRESH");

        btnRefresh.setPreferredSize(
                new Dimension(
                        140,
                        42
                )
        );


        searchGbc.gridx = 2;

        searchGbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        0
                );

        searchPanel.add(
                btnRefresh,
                searchGbc
        );


        topPanel.add(
                searchPanel
        );


        // Space
        topPanel.add(
                Box.createVerticalStrut(20)
        );


        // =====================================================
        // FORM PANEL
        // =====================================================

        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );

        formPanel.setBackground(
                BACKGROUND
        );


        GridBagConstraints formGbc =
                new GridBagConstraints();

        formGbc.fill =
                GridBagConstraints.HORIZONTAL;

        formGbc.anchor =
                GridBagConstraints.WEST;

        formGbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        18
                );


        // =====================================================
        // ITEM NAME
        // =====================================================

        JPanel itemPanel =
                createFieldPanel(
                        "Item Name"
                );


        txtItemName =
                new RoundedTextField(20);

        txtItemName.setPreferredSize(
                new Dimension(
                        200,
                        42
                )
        );

        itemPanel.add(
                txtItemName,
                BorderLayout.CENTER
        );


        formGbc.gridx = 0;
        formGbc.gridy = 0;

        formGbc.weightx = 1;

        formPanel.add(
                itemPanel,
                formGbc
        );


        // =====================================================
        // CATEGORY
        // =====================================================

        JPanel categoryPanel =
                createFieldPanel(
                        "Category"
                );


        cmbCategory =
                new JComboBox<>();

        cmbCategory.addItem(
                "Raw Material"
        );

        cmbCategory.addItem(
                "Dairy"
        );

        cmbCategory.addItem(
                "Beverage"
        );

        cmbCategory.addItem(
                "Packaging"
        );

        cmbCategory.addItem(
                "Other"
        );


        cmbCategory.setPreferredSize(
                new Dimension(
                        190,
                        42
                )
        );


        cmbCategory.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );


        categoryPanel.add(
                cmbCategory,
                BorderLayout.CENTER
        );


        formGbc.gridx = 1;

        formPanel.add(
                categoryPanel,
                formGbc
        );


        // =====================================================
        // QUANTITY
        // =====================================================

        JPanel quantityPanel =
                createFieldPanel(
                        "Quantity"
                );


        txtQuantity =
                new RoundedTextField(20);


        txtQuantity.setPreferredSize(
                new Dimension(
                        130,
                        42
                )
        );


        quantityPanel.add(
                txtQuantity,
                BorderLayout.CENTER
        );


        formGbc.gridx = 2;

        formPanel.add(
                quantityPanel,
                formGbc
        );


        // =====================================================
        // UNIT
        // =====================================================

        JPanel unitPanel =
                createFieldPanel(
                        "Unit"
                );


        txtUnit =
                new RoundedTextField(20);


        txtUnit.setPreferredSize(
                new Dimension(
                        120,
                        42
                )
        );


        unitPanel.add(
                txtUnit,
                BorderLayout.CENTER
        );


        formGbc.gridx = 3;

        formPanel.add(
                unitPanel,
                formGbc
        );


        // =====================================================
        // REORDER LEVEL
        // =====================================================

        JPanel reorderPanel =
                createFieldPanel(
                        "Reorder Level"
                );


        txtReorderLevel =
                new RoundedTextField(20);


        txtReorderLevel.setPreferredSize(
                new Dimension(
                        150,
                        42
                )
        );


        reorderPanel.add(
                txtReorderLevel,
                BorderLayout.CENTER
        );


        formGbc.gridx = 4;

        formGbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        0
                );

        formPanel.add(
                reorderPanel,
                formGbc
        );


        topPanel.add(
                formPanel
        );


        // =====================================================
        // STATUS + CRUD BUTTONS
        // =====================================================

        JPanel actionPanel =
                new JPanel(
                        new GridBagLayout()
                );

        actionPanel.setBackground(
                BACKGROUND
        );


        GridBagConstraints actionGbc =
                new GridBagConstraints();

        actionGbc.fill =
                GridBagConstraints.HORIZONTAL;

        actionGbc.insets =
                new Insets(
                        18,
                        0,
                        0,
                        15
                );


        // =====================================================
        // STATUS
        // =====================================================

        JPanel statusPanel =
                createFieldPanel(
                        "Status"
                );


        cmbStatus =
                new JComboBox<>();

        cmbStatus.addItem(
                "In Stock"
        );

        cmbStatus.addItem(
                "Low Stock"
        );

        cmbStatus.addItem(
                "Out of Stock"
        );


        cmbStatus.setPreferredSize(
                new Dimension(
                        180,
                        42
                )
        );


        cmbStatus.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );


        statusPanel.add(
                cmbStatus,
                BorderLayout.CENTER
        );


        actionGbc.gridx = 0;
        actionGbc.gridy = 0;

        actionGbc.weightx = 1;


        actionPanel.add(
                statusPanel,
                actionGbc
        );


        // =====================================================
        // ADD
        // =====================================================

        btnAdd =
                new RoundedButton("ADD");

        btnAdd.setPreferredSize(
                new Dimension(
                        140,
                        43
                )
        );


        actionGbc.gridx = 1;

        actionPanel.add(
                btnAdd,
                actionGbc
        );


        // =====================================================
        // UPDATE
        // =====================================================

        btnUpdate =
                new RoundedButton("UPDATE");

        btnUpdate.setPreferredSize(
                new Dimension(
                        150,
                        43
                )
        );


        actionGbc.gridx = 2;

        actionPanel.add(
                btnUpdate,
                actionGbc
        );


        // =====================================================
        // DELETE
        // =====================================================

        btnDelete =
                new RoundedButton("DELETE");

        btnDelete.setPreferredSize(
                new Dimension(
                        140,
                        43
                )
        );


        actionGbc.gridx = 3;

        actionPanel.add(
                btnDelete,
                actionGbc
        );


        // =====================================================
        // CLEAR
        // =====================================================

        btnClear =
                new RoundedButton("CLEAR");

        btnClear.setPreferredSize(
                new Dimension(
                        140,
                        43
                )
        );


        actionGbc.gridx = 4;

        actionGbc.insets =
                new Insets(
                        18,
                        0,
                        0,
                        0
                );


        actionPanel.add(
                btnClear,
                actionGbc
        );


        topPanel.add(
                actionPanel
        );


        // =====================================================
        // ADD TOP PANEL
        // =====================================================

        contentPanel.add(
                topPanel,
                BorderLayout.NORTH
        );


        // =====================================================
        // TABLE MODEL
        // =====================================================

        model =
                new DefaultTableModel() {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {

                        return false;
                    }
                };


        model.addColumn("ID");
        model.addColumn("Item Name");
        model.addColumn("Category");
        model.addColumn("Quantity");
        model.addColumn("Unit");
        model.addColumn("Reorder Level");
        model.addColumn("Status");


        // =====================================================
        // TABLE
        // =====================================================

        table =
                new JTable(model);


        table.setRowHeight(
                32
        );


        table.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );


        table.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                14
                        )
                );


        table.getTableHeader()
                .setPreferredSize(
                        new Dimension(
                                0,
                                35
                        )
                );


        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        table.setFillsViewportHeight(
                true
        );


        table.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS
        );


        table.getTableHeader()
                .setReorderingAllowed(false);


        // =====================================================
        // CENTER TABLE DATA
        // =====================================================

        DefaultTableCellRenderer center =
                new DefaultTableCellRenderer();


        center.setHorizontalAlignment(
                SwingConstants.CENTER
        );


        for (
                int i = 0;
                i < table.getColumnCount();
                i++
        ) {

            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(center);
        }


        // =====================================================
        // SCROLL PANE
        // =====================================================

        JScrollPane scrollPane =
                new JScrollPane(
                        table
                );


        scrollPane.getViewport()
                .setBackground(
                        Color.WHITE
                );


        scrollPane.setBackground(
                Color.WHITE
        );


        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(
                                170,
                                180,
                                190
                        )
                )
        );


        /*
         * IMPORTANT:
         *
         * Table is CENTER.
         *
         * So fullscreen/maximize garda
         * table automatically expand huncha.
         */
        contentPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // =====================================================
        // MAIN PANEL
        // =====================================================

        mainPanel.add(
                contentPanel,
                BorderLayout.CENTER
        );


        add(
                mainPanel,
                BorderLayout.CENTER
        );


        // =====================================================
        // TABLE SELECTION
        // =====================================================

        table.getSelectionModel()
                .addListSelectionListener(
                        (ListSelectionEvent e) -> {

                            if (
                                    !e.getValueIsAdjusting()
                            ) {

                                int row =
                                        table.getSelectedRow();


                                if (
                                        row != -1
                                ) {

                                    selectedInventoryId =
                                            Integer.parseInt(
                                                    model
                                                            .getValueAt(
                                                                    row,
                                                                    0
                                                            )
                                                            .toString()
                                            );


                                    txtItemName.setText(
                                            model
                                                    .getValueAt(
                                                            row,
                                                            1
                                                    )
                                                    .toString()
                                    );


                                    cmbCategory.setSelectedItem(
                                            model
                                                    .getValueAt(
                                                            row,
                                                            2
                                                    )
                                    );


                                    txtQuantity.setText(
                                            model
                                                    .getValueAt(
                                                            row,
                                                            3
                                                    )
                                                    .toString()
                                    );


                                    txtUnit.setText(
                                            model
                                                    .getValueAt(
                                                            row,
                                                            4
                                                    )
                                                    .toString()
                                    );


                                    txtReorderLevel.setText(
                                            model
                                                    .getValueAt(
                                                            row,
                                                            5
                                                    )
                                                    .toString()
                                    );


                                    cmbStatus.setSelectedItem(
                                            model
                                                    .getValueAt(
                                                            row,
                                                            6
                                                    )
                                    );
                                }
                            }
                        }
                );


        // =====================================================
        // ADD
        // =====================================================

        btnAdd.addActionListener(
                e -> {

                    if (!validateFields()) {
                        return;
                    }


                    try {

                        String itemName =
                                txtItemName
                                        .getText()
                                        .trim();


                        String category =
                                cmbCategory
                                        .getSelectedItem()
                                        .toString();


                        double quantity =
                                Double.parseDouble(
                                        txtQuantity
                                                .getText()
                                                .trim()
                                );


                        String unit =
                                txtUnit
                                        .getText()
                                        .trim();


                        double reorderLevel =
                                Double.parseDouble(
                                        txtReorderLevel
                                                .getText()
                                                .trim()
                                );


                        String status =
                                cmbStatus
                                        .getSelectedItem()
                                        .toString();


                        dao.addInventory(
                                itemName,
                                category,
                                quantity,
                                unit,
                                reorderLevel,
                                status
                        );


                        JOptionPane.showMessageDialog(
                                this,
                                "Inventory item added successfully.",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE
                        );


                        dao.loadInventory(
                                model
                        );


                        clearFields();


                    } catch (
                            NumberFormatException ex
                    ) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Quantity and Reorder Level must be numbers.",
                                "Invalid Input",
                                JOptionPane.WARNING_MESSAGE
                        );
                    }
                }
        );


        // =====================================================
        // UPDATE
        // =====================================================

        btnUpdate.addActionListener(
                e -> {

                    if (
                            selectedInventoryId == -1
                    ) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Please select an inventory item first.",
                                "No Item Selected",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }


                    if (!validateFields()) {
                        return;
                    }


                    try {

                        String itemName =
                                txtItemName
                                        .getText()
                                        .trim();


                        String category =
                                cmbCategory
                                        .getSelectedItem()
                                        .toString();


                        double quantity =
                                Double.parseDouble(
                                        txtQuantity
                                                .getText()
                                                .trim()
                                );


                        String unit =
                                txtUnit
                                        .getText()
                                        .trim();


                        double reorderLevel =
                                Double.parseDouble(
                                        txtReorderLevel
                                                .getText()
                                                .trim()
                                );


                        String status =
                                cmbStatus
                                        .getSelectedItem()
                                        .toString();


                        dao.updateInventory(
                                selectedInventoryId,
                                itemName,
                                category,
                                quantity,
                                unit,
                                reorderLevel,
                                status
                        );


                        JOptionPane.showMessageDialog(
                                this,
                                "Inventory item updated successfully.",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE
                        );


                        dao.loadInventory(
                                model
                        );


                        clearFields();


                    } catch (
                            NumberFormatException ex
                    ) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Quantity and Reorder Level must be numbers.",
                                "Invalid Input",
                                JOptionPane.WARNING_MESSAGE
                        );
                    }
                }
        );


        // =====================================================
        // DELETE
        // =====================================================

        btnDelete.addActionListener(
                e -> {

                    if (
                            selectedInventoryId == -1
                    ) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Please select an inventory item first.",
                                "No Item Selected",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }


                    int confirm =
                            JOptionPane.showConfirmDialog(
                                    this,
                                    "Are you sure you want to delete this item?",
                                    "Confirm Delete",
                                    JOptionPane.YES_NO_OPTION
                            );


                    if (
                            confirm ==
                                    JOptionPane.YES_OPTION
                    ) {

                        dao.deleteInventory(
                                selectedInventoryId
                        );


                        JOptionPane.showMessageDialog(
                                this,
                                "Inventory item deleted successfully.",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE
                        );


                        dao.loadInventory(
                                model
                        );


                        clearFields();
                    }
                }
        );


        // =====================================================
        // CLEAR
        // =====================================================

        btnClear.addActionListener(
                e -> clearFields()
        );


        // =====================================================
        // SEARCH
        // =====================================================

        btnSearch.addActionListener(
                e -> {

                    String search =
                            txtSearch
                                    .getText()
                                    .trim();


                    dao.searchInventory(
                            model,
                            search
                    );
                }
        );


        // =====================================================
        // REFRESH
        // =====================================================

        btnRefresh.addActionListener(
                e -> {

                    dao.loadInventory(
                            model
                    );


                    txtSearch.setText(
                            ""
                    );


                    clearFields();
                }
        );
    }


    // =========================================================
    // CREATE FIELD PANEL
    // =========================================================

    private JPanel createFieldPanel(
            String labelText
    ) {

        JPanel panel =
                new JPanel(
                        new BorderLayout(0, 7)
                );

        panel.setBackground(
                BACKGROUND
        );


        JLabel label =
                new JLabel(
                        labelText
                );


        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );


        panel.add(
                label,
                BorderLayout.NORTH
        );


        return panel;
    }


    // =========================================================
    // VALIDATION
    // =========================================================

    private boolean validateFields() {

        if (
                txtItemName
                        .getText()
                        .trim()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter item name.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        if (
                txtQuantity
                        .getText()
                        .trim()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter quantity.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        if (
                txtUnit
                        .getText()
                        .trim()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter unit.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        if (
                txtReorderLevel
                        .getText()
                        .trim()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter reorder level.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        return true;
    }


    // =========================================================
    // CLEAR FIELDS
    // =========================================================

    private void clearFields() {

        txtItemName.setText(
                ""
        );

        txtQuantity.setText(
                ""
        );

        txtUnit.setText(
                ""
        );

        txtReorderLevel.setText(
                ""
        );


        cmbCategory.setSelectedIndex(
                0
        );


        cmbStatus.setSelectedIndex(
                0
        );


        selectedInventoryId = -1;


        table.clearSelection();
    }
}