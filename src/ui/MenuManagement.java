package ui;

import components.RoundedButton;
import components.RoundedTextField;
import dao.MenuDAO;
import model.MenuItem;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MenuManagement extends JPanel {

    // =========================================================
    // COMPONENTS
    // =========================================================

    private RoundedTextField txtItemName;
    private RoundedTextField txtPrice;
    private RoundedTextField txtSearch;

    private JComboBox<String> cmbCategory;
    private JComboBox<String> cmbStatus;

    private RoundedButton btnAdd;
    private RoundedButton btnUpdate;
    private RoundedButton btnDelete;
    private RoundedButton btnClear;

    private JTable table;
    private DefaultTableModel model;

    private MenuDAO dao = new MenuDAO();

    private int selectedId = -1;


    // =========================================================
    // COLORS
    // =========================================================

    private final Color BACKGROUND =
            new Color(245, 245, 245);

    private final Color TEXT =
            new Color(45, 45, 45);

    private final Color MUTED =
            new Color(110, 110, 110);


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public MenuManagement() {

        /*
         * IMPORTANT:
         * No setLayout(null)
         *
         * BorderLayout + GridBagLayout makes this
         * screen responsive.
         */
        setLayout(
                new BorderLayout()
        );

        setBackground(
                BACKGROUND
        );

        initializeComponents();

        dao.loadMenuItems(model);
    }


    // =========================================================
    // CLEAR FIELDS
    // =========================================================

    private void clearFields() {

        txtItemName.setText("");

        txtPrice.setText("");

        cmbCategory.setSelectedIndex(0);

        cmbStatus.setSelectedIndex(0);

        table.clearSelection();

        selectedId = -1;

        txtItemName.requestFocus();
    }


    // =========================================================
    // ADD MENU ITEM
    // =========================================================

    private void addMenuItem() {

        try {

            String itemName =
                    txtItemName.getText().trim();

            String category =
                    cmbCategory
                            .getSelectedItem()
                            .toString();

            String status =
                    cmbStatus
                            .getSelectedItem()
                            .toString();


            // -------------------------------------------------
            // VALIDATION
            // -------------------------------------------------

            if (
                    itemName.isEmpty()
                            ||
                            txtPrice.getText()
                                    .trim()
                                    .isEmpty()
            ) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields."
                );

                return;
            }


            // -------------------------------------------------
            // PRICE
            // -------------------------------------------------

            double price =
                    Double.parseDouble(
                            txtPrice
                                    .getText()
                                    .trim()
                    );


            // -------------------------------------------------
            // CREATE ITEM
            // -------------------------------------------------

            MenuItem item =
                    new MenuItem(
                            itemName,
                            category,
                            price,
                            status
                    );


            // -------------------------------------------------
            // ADD TO DATABASE
            // -------------------------------------------------

            if (
                    dao.addMenuItem(item)
            ) {

                JOptionPane.showMessageDialog(
                        this,
                        "Menu Item Added Successfully!"
                );

                dao.loadMenuItems(model);

                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to add item."
                );
            }


        } catch (
                NumberFormatException ex
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Price must be a number."
            );
        }
    }


    // =========================================================
    // UPDATE MENU ITEM
    // =========================================================

    private void updateMenuItem() {

        if (
                selectedId == -1
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an item to update."
            );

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

            String priceText =
                    txtPrice
                            .getText()
                            .trim();

            String status =
                    cmbStatus
                            .getSelectedItem()
                            .toString();


            // -------------------------------------------------
            // VALIDATION
            // -------------------------------------------------

            if (
                    itemName.isEmpty()
                            ||
                            priceText.isEmpty()
            ) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields."
                );

                return;
            }


            double price =
                    Double.parseDouble(
                            priceText
                    );


            // -------------------------------------------------
            // CREATE ITEM
            // -------------------------------------------------

            MenuItem item =
                    new MenuItem();


            item.setId(
                    selectedId
            );

            item.setItemName(
                    itemName
            );

            item.setCategory(
                    category
            );

            item.setPrice(
                    price
            );

            item.setStatus(
                    status
            );


            // -------------------------------------------------
            // UPDATE DATABASE
            // -------------------------------------------------

            if (
                    dao.updateMenuItem(item)
            ) {

                dao.loadMenuItems(model);

                table.clearSelection();

                clearFields();

                JOptionPane.showMessageDialog(
                        this,
                        "Updated Successfully"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Update Failed!"
                );
            }


        } catch (
                NumberFormatException e
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Price must be a valid number."
            );


        } catch (
                Exception e
        ) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }


    // =========================================================
    // DELETE MENU ITEM
    // =========================================================

    private void deleteMenuItem() {

        if (
                selectedId == -1
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an item to delete."
            );

            return;
        }


        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this item?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


        if (
                choice ==
                        JOptionPane.YES_OPTION
        ) {

            if (
                    dao.deleteMenuItem(
                            selectedId
                    )
            ) {

                JOptionPane.showMessageDialog(
                        this,
                        "Menu Item Deleted Successfully!"
                );

                dao.loadMenuItems(model);

                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to delete item."
                );
            }
        }
    }


    // =========================================================
    // SEARCH
    // =========================================================

    private void searchItems() {

        String keyword =
                txtSearch
                        .getText()
                        .trim();


        if (
                keyword.isEmpty()
        ) {

            dao.loadMenuItems(
                    model
            );

        } else {

            dao.searchMenuItems(
                    keyword,
                    model
            );
        }
    }


    // =========================================================
    // INITIALIZE COMPONENTS
    // =========================================================

    private void initializeComponents() {

        // =====================================================
        // MAIN PANEL
        // =====================================================

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout(
                                0,
                                20
                        )
                );

        mainPanel.setBackground(
                BACKGROUND
        );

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
                new JLabel(
                        "Menu Management"
                );


        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );


        title.setForeground(
                TEXT
        );


        mainPanel.add(
                title,
                BorderLayout.NORTH
        );


        // =====================================================
        // TOP FORM AREA
        // =====================================================

        JPanel topArea =
                new JPanel(
                        new BorderLayout(
                                0,
                                15
                        )
                );


        topArea.setBackground(
                BACKGROUND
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


        GridBagConstraints gbc =
                new GridBagConstraints();


        gbc.insets =
                new Insets(
                        0,
                        0,
                        5,
                        18
                );


        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        gbc.anchor =
                GridBagConstraints.WEST;


        // =====================================================
        // ITEM NAME
        // =====================================================

        JLabel lblItem =
                new JLabel(
                        "Item Name"
                );


        lblItem.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );


        gbc.gridx = 0;
        gbc.gridy = 0;

        gbc.weightx = 1.2;


        formPanel.add(
                lblItem,
                gbc
        );


        // =====================================================
        // CATEGORY
        // =====================================================

        JLabel lblCategory =
                new JLabel(
                        "Category"
                );


        lblCategory.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );


        gbc.gridx = 1;
        gbc.gridy = 0;

        gbc.weightx = 1.0;


        formPanel.add(
                lblCategory,
                gbc
        );


        // =====================================================
        // PRICE
        // =====================================================

        JLabel lblPrice =
                new JLabel(
                        "Price"
                );


        lblPrice.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );


        gbc.gridx = 2;
        gbc.gridy = 0;

        gbc.weightx = 0.65;


        formPanel.add(
                lblPrice,
                gbc
        );


        // =====================================================
        // STATUS
        // =====================================================

        JLabel lblStatus =
                new JLabel(
                        "Status"
                );


        lblStatus.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );


        gbc.gridx = 3;
        gbc.gridy = 0;

        gbc.weightx = 0.8;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        5,
                        0
                );


        formPanel.add(
                lblStatus,
                gbc
        );


        // =====================================================
        // ITEM NAME FIELD
        // =====================================================

        txtItemName =
                new RoundedTextField(
                        20
                );


        txtItemName.setPreferredSize(
                new Dimension(
                        0,
                        42
                )
        );


        gbc.gridx = 0;
        gbc.gridy = 1;

        gbc.weightx = 1.2;


        gbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        18
                );


        formPanel.add(
                txtItemName,
                gbc
        );


        // =====================================================
        // CATEGORY COMBO
        // =====================================================

        cmbCategory =
                new JComboBox<>();


        cmbCategory.addItem(
                "Coffee"
        );

        cmbCategory.addItem(
                "Tea"
        );

        cmbCategory.addItem(
                "Cold Drinks"
        );

        cmbCategory.addItem(
                "Dessert"
        );

        cmbCategory.addItem(
                "Snacks"
        );


        cmbCategory.setPreferredSize(
                new Dimension(
                        0,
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


        gbc.gridx = 1;
        gbc.gridy = 1;

        gbc.weightx = 1.0;


        formPanel.add(
                cmbCategory,
                gbc
        );


        // =====================================================
        // PRICE FIELD
        // =====================================================

        txtPrice =
                new RoundedTextField(
                        20
                );


        txtPrice.setPreferredSize(
                new Dimension(
                        0,
                        42
                )
        );


        gbc.gridx = 2;
        gbc.gridy = 1;

        gbc.weightx = 0.65;


        formPanel.add(
                txtPrice,
                gbc
        );


        // =====================================================
        // STATUS COMBO
        // =====================================================

        cmbStatus =
                new JComboBox<>();


        cmbStatus.addItem(
                "Available"
        );

        cmbStatus.addItem(
                "Unavailable"
        );


        cmbStatus.setPreferredSize(
                new Dimension(
                        0,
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


        gbc.gridx = 3;
        gbc.gridy = 1;

        gbc.weightx = 0.8;


        gbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        0
                );


        formPanel.add(
                cmbStatus,
                gbc
        );


        // =====================================================
        // ADD FORM
        // =====================================================

        topArea.add(
                formPanel,
                BorderLayout.NORTH
        );


        // =====================================================
        // BUTTON + SEARCH AREA
        // =====================================================

        JPanel actionPanel =
                new JPanel(
                        new BorderLayout(
                                20,
                                0
                        )
                );


        actionPanel.setBackground(
                BACKGROUND
        );


        // =====================================================
        // BUTTONS
        // =====================================================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                15,
                                0
                        )
                );


        buttonPanel.setBackground(
                BACKGROUND
        );


        // -----------------------------------------------------
        // ADD
        // -----------------------------------------------------

        btnAdd =
                new RoundedButton(
                        "ADD"
                );


        btnAdd.setPreferredSize(
                new Dimension(
                        140,
                        45
                )
        );


        btnAdd.addActionListener(
                e -> addMenuItem()
        );


        // -----------------------------------------------------
        // UPDATE
        // -----------------------------------------------------

        btnUpdate =
                new RoundedButton(
                        "UPDATE"
                );


        btnUpdate.setPreferredSize(
                new Dimension(
                        140,
                        45
                )
        );


        btnUpdate.addActionListener(
                e -> updateMenuItem()
        );


        // -----------------------------------------------------
        // DELETE
        // -----------------------------------------------------

        btnDelete =
                new RoundedButton(
                        "DELETE"
                );


        btnDelete.setPreferredSize(
                new Dimension(
                        140,
                        45
                )
        );


        btnDelete.addActionListener(
                e -> deleteMenuItem()
        );


        // -----------------------------------------------------
        // CLEAR
        // -----------------------------------------------------

        btnClear =
                new RoundedButton(
                        "CLEAR"
                );


        btnClear.setPreferredSize(
                new Dimension(
                        140,
                        45
                )
        );


        btnClear.addActionListener(
                e -> clearFields()
        );


        buttonPanel.add(
                btnAdd
        );

        buttonPanel.add(
                btnUpdate
        );

        buttonPanel.add(
                btnDelete
        );

        buttonPanel.add(
                btnClear
        );


        actionPanel.add(
                buttonPanel,
                BorderLayout.WEST
        );


        // =====================================================
        // SEARCH PANEL
        // =====================================================

        JPanel searchPanel =
                new JPanel(
                        new BorderLayout(
                                8,
                                0
                        )
                );


        searchPanel.setBackground(
                BACKGROUND
        );


        JLabel lblSearch =
                new JLabel(
                        "Search"
                );


        lblSearch.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );


        txtSearch =
                new RoundedTextField(
                        20
                );


        txtSearch.setPreferredSize(
                new Dimension(
                        230,
                        45
                )
        );


        searchPanel.add(
                lblSearch,
                BorderLayout.WEST
        );


        searchPanel.add(
                txtSearch,
                BorderLayout.CENTER
        );


        actionPanel.add(
                searchPanel,
                BorderLayout.EAST
        );


        topArea.add(
                actionPanel,
                BorderLayout.CENTER
        );


        mainPanel.add(
                topArea,
                BorderLayout.CENTER
        );


        // =====================================================
        // TABLE
        // =====================================================

        model =
                new DefaultTableModel();


        model.addColumn(
                "ID"
        );

        model.addColumn(
                "Item Name"
        );

        model.addColumn(
                "Category"
        );

        model.addColumn(
                "Price"
        );

        model.addColumn(
                "Status"
        );


        // =====================================================
        // TABLE
        // =====================================================

        table =
                new JTable(
                        model
                );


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


        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        table.setFillsViewportHeight(
                true
        );


        table.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS
        );


        // =====================================================
        // HEADER
        // =====================================================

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
                                32
                        )
                );


        // =====================================================
        // TABLE COLUMN WIDTH
        // =====================================================

        table.getColumnModel()
                .getColumn(0)
                .setPreferredWidth(70);


        table.getColumnModel()
                .getColumn(1)
                .setPreferredWidth(250);


        table.getColumnModel()
                .getColumn(2)
                .setPreferredWidth(220);


        table.getColumnModel()
                .getColumn(3)
                .setPreferredWidth(150);


        table.getColumnModel()
                .getColumn(4)
                .setPreferredWidth(180);


        // =====================================================
        // SCROLL PANE
        // =====================================================

        JScrollPane scrollPane =
                new JScrollPane(
                        table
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


        // =====================================================
        // TABLE SECTION
        // =====================================================

        JPanel tablePanel =
                new JPanel(
                        new BorderLayout()
                );


        tablePanel.setBackground(
                BACKGROUND
        );


        tablePanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        mainPanel.add(
                tablePanel,
                BorderLayout.SOUTH
        );


        // =====================================================
        // DOCUMENT LISTENER
        // =====================================================

        txtSearch
                .getDocument()
                .addDocumentListener(
                        new DocumentListener() {

                            @Override
                            public void insertUpdate(
                                    DocumentEvent e
                            ) {

                                searchItems();
                            }


                            @Override
                            public void removeUpdate(
                                    DocumentEvent e
                            ) {

                                searchItems();
                            }


                            @Override
                            public void changedUpdate(
                                    DocumentEvent e
                            ) {

                                searchItems();
                            }
                        }
                );


        // =====================================================
        // TABLE SELECTION
        // =====================================================

        table.getSelectionModel()
                .addListSelectionListener(
                        e -> {

                            if (
                                    !e.getValueIsAdjusting()
                            ) {

                                int row =
                                        table.getSelectedRow();


                                if (
                                        row != -1
                                ) {

                                    selectedId =
                                            Integer.parseInt(
                                                    model.getValueAt(
                                                            row,
                                                            0
                                                    ).toString()
                                            );


                                    txtItemName.setText(
                                            model.getValueAt(
                                                    row,
                                                    1
                                            ).toString()
                                    );


                                    cmbCategory.setSelectedItem(
                                            model.getValueAt(
                                                    row,
                                                    2
                                            ).toString()
                                    );


                                    txtPrice.setText(
                                            model.getValueAt(
                                                    row,
                                                    3
                                            ).toString()
                                    );


                                    cmbStatus.setSelectedItem(
                                            model.getValueAt(
                                                    row,
                                                    4
                                            ).toString()
                                    );
                                }
                            }
                        }
                );


        // =====================================================
        // ADD MAIN PANEL
        // =====================================================

        add(
                mainPanel,
                BorderLayout.CENTER
        );
    }
}