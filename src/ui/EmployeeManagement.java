package ui;

import components.RoundedButton;
import components.RoundedTextField;
import dao.EmployeeDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EmployeeManagement extends JPanel {

    // =========================================================
    // TEXT FIELDS
    // =========================================================

    private RoundedTextField txtSearch;
    private RoundedTextField txtName;
    private RoundedTextField txtPhone;
    private RoundedTextField txtEmail;
    private RoundedTextField txtAddress;

    // =========================================================
    // COMBO BOX
    // =========================================================

    private JComboBox<String> cmbRole;

    // =========================================================
    // BUTTONS
    // =========================================================

    private RoundedButton btnSearch;
    private RoundedButton btnRefresh;
    private RoundedButton btnAdd;
    private RoundedButton btnUpdate;
    private RoundedButton btnDelete;
    private RoundedButton btnClear;

    // =========================================================
    // TABLE
    // =========================================================

    private JTable table;
    private DefaultTableModel model;

    // =========================================================
    // DAO
    // =========================================================

    private final EmployeeDAO dao = new EmployeeDAO();

    // =========================================================
    // SELECTED EMPLOYEE
    // =========================================================

    private int selectedEmployeeId = -1;

    // =========================================================
    // COLORS
    // =========================================================

    private static final Color BACKGROUND =
            new Color(245, 245, 245);

    private static final Color DARK_BROWN =
            new Color(45, 33, 25);

    private static final Color ORANGE =
            new Color(210, 137, 61);

    private static final Color LIGHT_BORDER =
            new Color(210, 210, 210);

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public EmployeeManagement() {

        setLayout(new BorderLayout());

        setBackground(BACKGROUND);

        setBorder(
                new EmptyBorder(
                        25,
                        30,
                        25,
                        30
                )
        );

        initializeComponents();

        // Load employees from database
        dao.loadEmployees(model);
    }

    // =========================================================
    // INITIALIZE COMPONENTS
    // =========================================================

    private void initializeComponents() {

        // =====================================================
        // MAIN CONTAINER
        // =====================================================

        JPanel mainPanel =
                new JPanel(new BorderLayout(0, 20));

        mainPanel.setBackground(BACKGROUND);

        add(
                mainPanel,
                BorderLayout.CENTER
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

        topPanel.setBackground(BACKGROUND);

        mainPanel.add(
                topPanel,
                BorderLayout.NORTH
        );

        // =====================================================
        // TITLE
        // =====================================================

        JLabel title =
                new JLabel("Employee Management");

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        30
                )
        );

        title.setForeground(DARK_BROWN);

        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        topPanel.add(title);

        topPanel.add(
                Box.createVerticalStrut(12)
        );

        // =====================================================
        // SEARCH PANEL
        // =====================================================

        JPanel searchPanel =
                new JPanel(
                        new GridBagLayout()
                );

        searchPanel.setBackground(BACKGROUND);

        searchPanel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        topPanel.add(searchPanel);

        GridBagConstraints searchGbc =
                new GridBagConstraints();

        searchGbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        15
                );

        searchGbc.gridy = 0;

        // =====================================================
        // SEARCH LABEL
        // =====================================================

        JLabel lblSearch =
                new JLabel("Search");

        lblSearch.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        lblSearch.setForeground(DARK_BROWN);

        searchGbc.gridx = 0;

        searchGbc.weightx = 0;

        searchGbc.fill =
                GridBagConstraints.NONE;

        searchPanel.add(
                lblSearch,
                searchGbc
        );

        // =====================================================
        // SEARCH FIELD
        // =====================================================

        txtSearch =
                new RoundedTextField(20);

        txtSearch.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        searchGbc.gridx = 1;

        searchGbc.weightx = 1.0;

        searchGbc.fill =
                GridBagConstraints.HORIZONTAL;

        searchPanel.add(
                txtSearch,
                searchGbc
        );

        // =====================================================
        // SEARCH BUTTON
        // =====================================================

        btnSearch =
                new RoundedButton("SEARCH");

        btnSearch.setPreferredSize(
                new Dimension(
                        140,
                        42
                )
        );

        searchGbc.gridx = 2;

        searchGbc.weightx = 0;

        searchGbc.fill =
                GridBagConstraints.NONE;

        searchPanel.add(
                btnSearch,
                searchGbc
        );

        // =====================================================
        // REFRESH BUTTON
        // =====================================================

        btnRefresh =
                new RoundedButton("REFRESH");

        btnRefresh.setPreferredSize(
                new Dimension(
                        140,
                        42
                )
        );

        searchGbc.gridx = 3;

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

        // =====================================================
        // SPACE
        // =====================================================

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

        formPanel.setBackground(BACKGROUND);

        formPanel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        topPanel.add(formPanel);

        // =====================================================
        // FORM GRID
        // =====================================================

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.anchor =
                GridBagConstraints.NORTHWEST;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        18
                );

        // =====================================================
        // NAME
        // =====================================================

        JPanel namePanel =
                createFieldPanel(
                        "Name",
                        txtName =
                                new RoundedTextField(20)
                );

        gbc.gridx = 0;
        gbc.gridy = 0;

        gbc.weightx = 1.4;

        formPanel.add(
                namePanel,
                gbc
        );

        // =====================================================
        // PHONE
        // =====================================================

        JPanel phonePanel =
                createFieldPanel(
                        "Phone",
                        txtPhone =
                                new RoundedTextField(20)
                );

        gbc.gridx = 1;

        gbc.weightx = 1.1;

        formPanel.add(
                phonePanel,
                gbc
        );

        // =====================================================
        // EMAIL
        // =====================================================

        JPanel emailPanel =
                createFieldPanel(
                        "Email",
                        txtEmail =
                                new RoundedTextField(20)
                );

        gbc.gridx = 2;

        gbc.weightx = 1.5;

        formPanel.add(
                emailPanel,
                gbc
        );

        // =====================================================
        // ROLE
        // =====================================================

        JPanel rolePanel =
                new JPanel();

        rolePanel.setLayout(
                new BoxLayout(
                        rolePanel,
                        BoxLayout.Y_AXIS
                )
        );

        rolePanel.setBackground(BACKGROUND);

        JLabel lblRole =
                createLabel("Role");

        rolePanel.add(lblRole);

        rolePanel.add(
                Box.createVerticalStrut(7)
        );

        cmbRole =
                new JComboBox<>();

        cmbRole.addItem("Admin");
        cmbRole.addItem("Cashier");

        cmbRole.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        cmbRole.setPreferredSize(
                new Dimension(
                        150,
                        42
                )
        );

        cmbRole.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        42
                )
        );

        rolePanel.add(cmbRole);

        gbc.gridx = 3;

        gbc.weightx = 0.9;

        formPanel.add(
                rolePanel,
                gbc
        );

        // =====================================================
        // ADDRESS
        // =====================================================

        JPanel addressPanel =
                createFieldPanel(
                        "Address",
                        txtAddress =
                                new RoundedTextField(20)
                );

        gbc.gridx = 4;

        gbc.weightx = 1.2;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        0
                );

        formPanel.add(
                addressPanel,
                gbc
        );

        // =====================================================
        // BUTTON PANEL
        // =====================================================

        topPanel.add(
                Box.createVerticalStrut(18)
        );

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                15,
                                0
                        )
                );

        buttonPanel.setBackground(BACKGROUND);

        buttonPanel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        topPanel.add(buttonPanel);

        // =====================================================
        // ADD
        // =====================================================

        btnAdd =
                new RoundedButton("ADD");

        btnAdd.setPreferredSize(
                new Dimension(
                        140,
                        44
                )
        );

        buttonPanel.add(btnAdd);

        // =====================================================
        // UPDATE
        // =====================================================

        btnUpdate =
                new RoundedButton("UPDATE");

        btnUpdate.setPreferredSize(
                new Dimension(
                        140,
                        44
                )
        );

        buttonPanel.add(btnUpdate);

        // =====================================================
        // DELETE
        // =====================================================

        btnDelete =
                new RoundedButton("DELETE");

        btnDelete.setPreferredSize(
                new Dimension(
                        140,
                        44
                )
        );

        buttonPanel.add(btnDelete);

        // =====================================================
        // CLEAR
        // =====================================================

        btnClear =
                new RoundedButton("CLEAR");

        btnClear.setPreferredSize(
                new Dimension(
                        140,
                        44
                )
        );

        buttonPanel.add(btnClear);

        // =====================================================
        // TABLE
        // =====================================================

        createTable();

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(
                                170,
                                170,
                                170
                        )
                )
        );

        scrollPane.getViewport()
                .setBackground(Color.WHITE);

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // =====================================================
        // ACTIONS
        // =====================================================

        addActions();
    }

    // =========================================================
    // CREATE FIELD PANEL
    // =========================================================

    private JPanel createFieldPanel(
            String labelText,
            JComponent field
    ) {

        JPanel panel =
                new JPanel();

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        panel.setBackground(BACKGROUND);

        JLabel label =
                createLabel(labelText);

        panel.add(label);

        panel.add(
                Box.createVerticalStrut(7)
        );

        field.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        field.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        panel.add(field);

        return panel;
    }

    // =========================================================
    // CREATE LABEL
    // =========================================================

    private JLabel createLabel(
            String text
    ) {

        JLabel label =
                new JLabel(text);

        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        label.setForeground(DARK_BROWN);

        return label;
    }

    // =========================================================
    // CREATE TABLE
    // =========================================================

    private void createTable() {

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

        model.addColumn("Employee ID");
        model.addColumn("Employee Name");
        model.addColumn("Phone");
        model.addColumn("Email");
        model.addColumn("Role");
        model.addColumn("Address");

        table =
                new JTable(model);

        // =====================================================
        // TABLE BASIC SETTINGS
        // =====================================================

        table.setRowHeight(32);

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

        table.setGridColor(
                new Color(
                        190,
                        190,
                        190
                )
        );

        table.setShowGrid(true);

        table.setFillsViewportHeight(true);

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
                .setBackground(DARK_BROWN);

        table.getTableHeader()
                .setForeground(Color.WHITE);

        table.getTableHeader()
                .setReorderingAllowed(false);

        table.getTableHeader()
                .setResizingAllowed(true);

        table.getTableHeader()
                .setPreferredSize(
                        new Dimension(
                                0,
                                38
                        )
                );

        // =====================================================
        // CENTER ALIGNMENT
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
        // COLUMN WIDTH
        // =====================================================

        table.getColumnModel()
                .getColumn(0)
                .setPreferredWidth(100);

        table.getColumnModel()
                .getColumn(1)
                .setPreferredWidth(220);

        table.getColumnModel()
                .getColumn(2)
                .setPreferredWidth(160);

        table.getColumnModel()
                .getColumn(3)
                .setPreferredWidth(240);

        table.getColumnModel()
                .getColumn(4)
                .setPreferredWidth(120);

        table.getColumnModel()
                .getColumn(5)
                .setPreferredWidth(220);

        // =====================================================
        // TABLE SELECTION
        // =====================================================

        table.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (e.getValueIsAdjusting()) {
                        return;
                    }

                    int row =
                            table.getSelectedRow();

                    if (row == -1) {
                        return;
                    }

                    try {

                        selectedEmployeeId =
                                Integer.parseInt(
                                        getTableValue(
                                                row,
                                                0
                                        )
                                );

                        txtName.setText(
                                getTableValue(
                                        row,
                                        1
                                )
                        );

                        txtPhone.setText(
                                getTableValue(
                                        row,
                                        2
                                )
                        );

                        txtEmail.setText(
                                getTableValue(
                                        row,
                                        3
                                )
                        );

                        cmbRole.setSelectedItem(
                                getTableValue(
                                        row,
                                        4
                                )
                        );

                        txtAddress.setText(
                                getTableValue(
                                        row,
                                        5
                                )
                        );

                    } catch (Exception ex) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Unable to load selected employee.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                });
    }

    // =========================================================
    // ADD ALL ACTION LISTENERS
    // =========================================================

    private void addActions() {

        // =====================================================
        // ADD
        // =====================================================

        btnAdd.addActionListener(e -> {

            if (!validateFields()) {
                return;
            }

            String name =
                    txtName.getText().trim();

            String phone =
                    txtPhone.getText().trim();

            String email =
                    txtEmail.getText().trim();

            String role =
                    cmbRole.getSelectedItem()
                            .toString();

            String address =
                    txtAddress.getText().trim();

            try {

                dao.addEmployee(
                        name,
                        phone,
                        email,
                        role,
                        address
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Employee added successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dao.loadEmployees(model);

                clearFields();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to add employee.\n"
                                + ex.getMessage(),
                        "Database Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // =====================================================
        // UPDATE
        // =====================================================

        btnUpdate.addActionListener(e -> {

            if (selectedEmployeeId == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select an employee from the table first.",
                        "No Employee Selected",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (!validateFields()) {
                return;
            }

            String name =
                    txtName.getText().trim();

            String phone =
                    txtPhone.getText().trim();

            String email =
                    txtEmail.getText().trim();

            String role =
                    cmbRole.getSelectedItem()
                            .toString();

            String address =
                    txtAddress.getText().trim();

            try {

                dao.updateEmployee(
                        selectedEmployeeId,
                        name,
                        phone,
                        email,
                        role,
                        address
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Employee updated successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dao.loadEmployees(model);

                clearFields();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to update employee.\n"
                                + ex.getMessage(),
                        "Database Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // =====================================================
        // DELETE
        // =====================================================

        btnDelete.addActionListener(e -> {

            if (selectedEmployeeId == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select an employee from the table first.",
                        "No Employee Selected",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int confirm =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to delete this employee?",
                            "Confirm Delete",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                    );

            if (
                    confirm ==
                            JOptionPane.YES_OPTION
            ) {

                try {

                    dao.deleteEmployee(
                            selectedEmployeeId
                    );

                    JOptionPane.showMessageDialog(
                            this,
                            "Employee deleted successfully.",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    dao.loadEmployees(model);

                    clearFields();

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Unable to delete employee.\n"
                                    + ex.getMessage(),
                            "Database Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        // =====================================================
        // CLEAR
        // =====================================================

        btnClear.addActionListener(e -> {

            clearFields();

        });

        // =====================================================
        // SEARCH
        // =====================================================

        btnSearch.addActionListener(e -> {

            String search =
                    txtSearch.getText().trim();

            try {

                if (search.isEmpty()) {

                    dao.loadEmployees(model);

                } else {

                    dao.searchEmployees(
                            model,
                            search
                    );
                }

                clearFields();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to search employees.\n"
                                + ex.getMessage(),
                        "Search Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // =====================================================
        // REFRESH
        // =====================================================

        btnRefresh.addActionListener(e -> {

            txtSearch.setText("");

            dao.loadEmployees(model);

            clearFields();

        });

        // =====================================================
        // ENTER KEY SEARCH
        // =====================================================

        txtSearch.addActionListener(e -> {

            btnSearch.doClick();

        });
    }

    // =========================================================
    // GET TABLE VALUE
    // =========================================================

    private String getTableValue(
            int row,
            int column
    ) {

        Object value =
                model.getValueAt(
                        row,
                        column
                );

        return value == null
                ? ""
                : value.toString();
    }

    // =========================================================
    // VALIDATION
    // =========================================================

    private boolean validateFields() {

        // =====================================================
        // NAME
        // =====================================================

        if (
                txtName.getText()
                        .trim()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter employee name.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            txtName.requestFocus();

            return false;
        }

        // =====================================================
        // PHONE
        // =====================================================

        if (
                txtPhone.getText()
                        .trim()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter employee phone.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            txtPhone.requestFocus();

            return false;
        }

        // =====================================================
        // EMAIL
        // =====================================================

        if (
                txtEmail.getText()
                        .trim()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter employee email.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            txtEmail.requestFocus();

            return false;
        }

        // =====================================================
        // ROLE
        // =====================================================

        if (
                cmbRole.getSelectedItem() == null
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select employee role.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            cmbRole.requestFocus();

            return false;
        }

        // =====================================================
        // ADDRESS
        // =====================================================

        if (
                txtAddress.getText()
                        .trim()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter employee address.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            txtAddress.requestFocus();

            return false;
        }

        return true;
    }

    // =========================================================
    // CLEAR FIELDS
    // =========================================================

    private void clearFields() {

        txtName.setText("");

        txtPhone.setText("");

        txtEmail.setText("");

        txtAddress.setText("");

        cmbRole.setSelectedIndex(0);

        selectedEmployeeId = -1;

        if (table != null) {

            table.clearSelection();
        }

        txtName.requestFocus();
    }
}