package ui;

import components.RoundedButton;
import components.RoundedTextField;
import dao.CustomerDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CustomerManagement extends JPanel {

    private RoundedTextField txtSearch;
    private RoundedTextField txtName;
    private RoundedTextField txtPhone;
    private RoundedTextField txtEmail;
    private RoundedTextField txtAddress;

    private RoundedButton btnSearch;
    private RoundedButton btnRefresh;
    private RoundedButton btnAdd;
    private RoundedButton btnUpdate;
    private RoundedButton btnDelete;
    private RoundedButton btnClear;

    private JTable table;
    private DefaultTableModel model;

    private CustomerDAO dao = new CustomerDAO();

    private int selectedCustomerId = -1;

    // ================= COLORS =================

    private final Color BACKGROUND = new Color(245, 245, 245);
    private final Color DARK_BROWN = new Color(45, 33, 25);
    private final Color TEXT_COLOR = new Color(40, 40, 40);
    private final Color WHITE = Color.WHITE;


    public CustomerManagement() {

        setLayout(new BorderLayout());
        setBackground(BACKGROUND);

        initializeComponents();

        dao.loadCustomers(model);
    }


    // =========================================================
    // MAIN UI
    // =========================================================

    private void initializeComponents() {

        /*
         * Main container
         *
         * BorderLayout:
         *
         * NORTH   = Title + Search
         * CENTER  = Table
         * SOUTH   = Form + Buttons
         */

        JPanel mainPanel = new JPanel(new BorderLayout(0, 15));
        mainPanel.setBackground(BACKGROUND);

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        25,
                        30,
                        25,
                        30
                )
        );

        add(mainPanel, BorderLayout.CENTER);


        // =====================================================
        // TOP SECTION
        // =====================================================

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(BACKGROUND);


        // ================= TITLE =================

        JLabel title = new JLabel("Customer Management");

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

        topPanel.add(Box.createVerticalStrut(12));


        // =====================================================
        // SEARCH PANEL
        // =====================================================

        JPanel searchPanel = new JPanel(new GridBagLayout());

        searchPanel.setBackground(BACKGROUND);

        searchPanel.setAlignmentX(Component.LEFT_ALIGNMENT);


        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(0, 0, 0, 12);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weighty = 1;


        // SEARCH LABEL

        JLabel lblSearch = new JLabel("Search");

        lblSearch.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;

        searchPanel.add(
                lblSearch,
                gbc
        );


        // SEARCH FIELD

        txtSearch = new RoundedTextField(20);

        txtSearch.setPreferredSize(
                new Dimension(
                        300,
                        40
                )
        );

        gbc.gridx = 1;
        gbc.weightx = 1;

        searchPanel.add(
                txtSearch,
                gbc
        );


        // SEARCH BUTTON

        btnSearch =
                new RoundedButton("SEARCH");

        btnSearch.setPreferredSize(
                new Dimension(
                        130,
                        40
                )
        );

        gbc.gridx = 2;
        gbc.weightx = 0;

        searchPanel.add(
                btnSearch,
                gbc
        );


        // REFRESH BUTTON

        btnRefresh =
                new RoundedButton("REFRESH");

        btnRefresh.setPreferredSize(
                new Dimension(
                        130,
                        40
                )
        );

        gbc.gridx = 3;

        searchPanel.add(
                btnRefresh,
                gbc
        );


        topPanel.add(searchPanel);

        mainPanel.add(
                topPanel,
                BorderLayout.NORTH
        );


        // =====================================================
        // TABLE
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


        model.addColumn("Customer ID");
        model.addColumn("Customer Name");
        model.addColumn("Phone");
        model.addColumn("Email");
        model.addColumn("Address");


        table = new JTable(model);

        table.setRowHeight(32);

        table.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );


        // =====================================================
        // TABLE HEADER
        // =====================================================

        table.getTableHeader().setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        table.getTableHeader().setBackground(
                DARK_BROWN
        );

        table.getTableHeader().setForeground(
                WHITE
        );

        table.getTableHeader()
                .setReorderingAllowed(false);

        table.getTableHeader()
                .setResizingAllowed(false);

        table.getTableHeader()
                .setPreferredSize(
                        new Dimension(
                                0,
                                35
                        )
                );


        // =====================================================
        // TABLE DATA CENTER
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
                .setPreferredWidth(250);

        table.getColumnModel()
                .getColumn(2)
                .setPreferredWidth(180);

        table.getColumnModel()
                .getColumn(3)
                .setPreferredWidth(280);

        table.getColumnModel()
                .getColumn(4)
                .setPreferredWidth(280);


        // =====================================================
        // TABLE SCROLL PANE
        // =====================================================

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBackground(WHITE);

        scrollPane.getViewport()
                .setBackground(WHITE);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(190, 190, 190)
                )
        );


        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // =====================================================
        // BOTTOM SECTION
        // =====================================================

        JPanel bottomPanel =
                new JPanel(
                        new BorderLayout(
                                0,
                                12
                        )
                );

        bottomPanel.setBackground(
                BACKGROUND
        );


        // =====================================================
        // CUSTOMER FORM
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

        formGbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        15
                );

        formGbc.fill =
                GridBagConstraints.HORIZONTAL;

        formGbc.weighty = 1;


        // ================= NAME =================

        JPanel namePanel =
                createFieldPanel("Name");

        txtName =
                new RoundedTextField(20);

        txtName.setPreferredSize(
                new Dimension(
                        200,
                        40
                )
        );

        namePanel.add(
                txtName,
                BorderLayout.CENTER
        );


        formGbc.gridx = 0;
        formGbc.weightx = 1;

        formPanel.add(
                namePanel,
                formGbc
        );


        // ================= PHONE =================

        JPanel phonePanel =
                createFieldPanel("Phone");

        txtPhone =
                new RoundedTextField(20);

        txtPhone.setPreferredSize(
                new Dimension(
                        170,
                        40
                )
        );

        phonePanel.add(
                txtPhone,
                BorderLayout.CENTER
        );


        formGbc.gridx = 1;
        formGbc.weightx = 1;

        formPanel.add(
                phonePanel,
                formGbc
        );


        // ================= EMAIL =================

        JPanel emailPanel =
                createFieldPanel("Email");

        txtEmail =
                new RoundedTextField(20);

        txtEmail.setPreferredSize(
                new Dimension(
                        220,
                        40
                )
        );

        emailPanel.add(
                txtEmail,
                BorderLayout.CENTER
        );


        formGbc.gridx = 2;
        formGbc.weightx = 1;

        formPanel.add(
                emailPanel,
                formGbc
        );


        // ================= ADDRESS =================

        JPanel addressPanel =
                createFieldPanel("Address");

        txtAddress =
                new RoundedTextField(20);

        txtAddress.setPreferredSize(
                new Dimension(
                        250,
                        40
                )
        );

        addressPanel.add(
                txtAddress,
                BorderLayout.CENTER
        );


        formGbc.gridx = 3;
        formGbc.weightx = 1;

        formPanel.add(
                addressPanel,
                formGbc
        );


        bottomPanel.add(
                formPanel,
                BorderLayout.NORTH
        );


        // =====================================================
        // CRUD BUTTONS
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


        btnAdd =
                new RoundedButton("ADD");

        btnAdd.setPreferredSize(
                new Dimension(
                        135,
                        42
                )
        );


        btnUpdate =
                new RoundedButton("UPDATE");

        btnUpdate.setPreferredSize(
                new Dimension(
                        135,
                        42
                )
        );


        btnDelete =
                new RoundedButton("DELETE");

        btnDelete.setPreferredSize(
                new Dimension(
                        135,
                        42
                )
        );


        btnClear =
                new RoundedButton("CLEAR");

        btnClear.setPreferredSize(
                new Dimension(
                        135,
                        42
                )
        );


        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);


        bottomPanel.add(
                buttonPanel,
                BorderLayout.CENTER
        );


        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );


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


                    selectedCustomerId =
                            Integer.parseInt(
                                    model.getValueAt(
                                            row,
                                            0
                                    ).toString()
                            );


                    txtName.setText(
                            model.getValueAt(
                                    row,
                                    1
                            ).toString()
                    );


                    txtPhone.setText(
                            model.getValueAt(
                                    row,
                                    2
                            ).toString()
                    );


                    txtEmail.setText(
                            model.getValueAt(
                                    row,
                                    3
                            ).toString()
                    );


                    txtAddress.setText(
                            model.getValueAt(
                                    row,
                                    4
                            ).toString()
                    );

                });


        // =====================================================
        // ADD BUTTON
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

            String address =
                    txtAddress.getText().trim();


            dao.addCustomer(
                    name,
                    phone,
                    email,
                    address
            );


            JOptionPane.showMessageDialog(
                    this,
                    "Customer added successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );


            dao.loadCustomers(model);

            clearFields();

        });


        // =====================================================
        // UPDATE BUTTON
        // =====================================================

        btnUpdate.addActionListener(e -> {

            if (selectedCustomerId == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a customer first.",
                        "No Customer Selected",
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

            String address =
                    txtAddress.getText().trim();


            dao.updateCustomer(
                    selectedCustomerId,
                    name,
                    phone,
                    email,
                    address
            );


            JOptionPane.showMessageDialog(
                    this,
                    "Customer updated successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );


            dao.loadCustomers(model);

            clearFields();

        });


        // =====================================================
        // DELETE BUTTON
        // =====================================================

        btnDelete.addActionListener(e -> {

            if (selectedCustomerId == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a customer first.",
                        "No Customer Selected",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            int confirm =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to delete this customer?",
                            "Confirm Delete",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                    );


            if (
                    confirm ==
                            JOptionPane.YES_OPTION
            ) {

                dao.deleteCustomer(
                        selectedCustomerId
                );


                JOptionPane.showMessageDialog(
                        this,
                        "Customer deleted successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );


                dao.loadCustomers(model);

                clearFields();
            }

        });


        // =====================================================
        // CLEAR BUTTON
        // =====================================================

        btnClear.addActionListener(e -> {

            clearFields();

        });


        // =====================================================
        // SEARCH BUTTON
        // =====================================================

        btnSearch.addActionListener(e -> {

            String search =
                    txtSearch.getText().trim();


            if (search.isEmpty()) {

                dao.loadCustomers(model);

            } else {

                dao.searchCustomers(
                        model,
                        search
                );
            }

        });


        // =====================================================
        // REFRESH BUTTON
        // =====================================================

        btnRefresh.addActionListener(e -> {

            txtSearch.setText("");

            dao.loadCustomers(model);

            clearFields();

        });


        // =====================================================
        // ENTER KEY = SEARCH
        // =====================================================

        txtSearch.addActionListener(e -> {

            btnSearch.doClick();

        });
    }


    // =========================================================
    // FIELD PANEL
    // =========================================================

    private JPanel createFieldPanel(
            String labelText
    ) {

        JPanel panel =
                new JPanel(
                        new BorderLayout(
                                0,
                                6
                        )
                );

        panel.setBackground(
                BACKGROUND
        );


        JLabel label =
                new JLabel(labelText);

        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        label.setForeground(
                TEXT_COLOR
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
                txtName.getText()
                        .trim()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter customer name.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            txtName.requestFocus();

            return false;
        }


        if (
                txtPhone.getText()
                        .trim()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter customer phone.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            txtPhone.requestFocus();

            return false;
        }


        if (
                txtEmail.getText()
                        .trim()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter customer email.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            txtEmail.requestFocus();

            return false;
        }


        if (
                txtAddress.getText()
                        .trim()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter customer address.",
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

        selectedCustomerId = -1;

        table.clearSelection();

        txtName.requestFocus();
    }
}