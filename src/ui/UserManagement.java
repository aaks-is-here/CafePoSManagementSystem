package ui;

import components.RoundedButton;
import components.RoundedTextField;
import dao.UserDAO;
import service.EmailService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;


public class UserManagement extends JPanel {

    private RoundedTextField txtSearch;

    private RoundedButton btnSearch;
    private RoundedButton btnRefresh;
    private RoundedButton btnApprove;
    private RoundedButton btnReject;

    private JTable table;
    private DefaultTableModel model;

    private UserDAO dao = new UserDAO();

    private int selectedUserId = -1;


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public UserManagement() {

        // BorderLayout => panel puri space ma stretch hunchha
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245));
        setBorder(new EmptyBorder(20, 30, 30, 30));

        initializeComponents();

        dao.loadUsers(model);
    }


    // =========================================================
    // INITIALIZE COMPONENTS
    // =========================================================

    private void initializeComponents() {

        // -----------------------------------------------------
        // TOP SECTION (TITLE + SEARCH ROW)
        // -----------------------------------------------------

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setOpaque(false);

        JLabel title = new JLabel("User Registration Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(new Color(45, 33, 25));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        topPanel.add(title);
        topPanel.add(Box.createVerticalStrut(12));


        // -----------------------------------------------------
        // SEARCH ROW
        // -----------------------------------------------------

        JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        searchRow.setOpaque(false);
        searchRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSearch = new JLabel("Search");
        lblSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSearch.setBorder(new EmptyBorder(0, 0, 0, 15));

        txtSearch = new RoundedTextField(20);
        txtSearch.setPreferredSize(new Dimension(350, 38));

        btnSearch = new RoundedButton("SEARCH");
        btnRefresh = new RoundedButton("REFRESH");
        btnApprove = new RoundedButton("APPROVE");
        btnReject = new RoundedButton("REJECT");

        Dimension btnSize = new Dimension(120, 38);
        btnSearch.setPreferredSize(btnSize);
        btnRefresh.setPreferredSize(btnSize);
        btnApprove.setPreferredSize(btnSize);
        btnReject.setPreferredSize(btnSize);

        searchRow.add(lblSearch);
        searchRow.add(txtSearch);
        searchRow.add(Box.createHorizontalStrut(18));
        searchRow.add(btnSearch);
        searchRow.add(Box.createHorizontalStrut(15));
        searchRow.add(btnRefresh);
        searchRow.add(Box.createHorizontalStrut(15));
        searchRow.add(btnApprove);
        searchRow.add(Box.createHorizontalStrut(15));
        searchRow.add(btnReject);

        topPanel.add(searchRow);
        topPanel.add(Box.createVerticalStrut(20));

        add(topPanel, BorderLayout.NORTH);


        // =====================================================
        // TABLE MODEL
        // =====================================================

        model = new DefaultTableModel() {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        model.addColumn("User ID");
        model.addColumn("Username");
        model.addColumn("Full Name");
        model.addColumn("Email");
        model.addColumn("Role");
        model.addColumn("Status");


        // =====================================================
        // TABLE
        // =====================================================

        table = new JTable(model);

        table.setRowHeight(34);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Empty area ma pani white background fill garne
        table.setFillsViewportHeight(true);

        // Window resize huda columns pani auto stretch hunchha
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);


        // -----------------------------------------------------
        // TABLE HEADER
        // -----------------------------------------------------

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(45, 33, 25));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setPreferredSize(new Dimension(0, 34));


        // =====================================================
        // CENTER ALIGNMENT
        // =====================================================

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }


        // =====================================================
        // COLUMN WIDTH (preferred = proportion matra)
        // =====================================================

        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(160);
        table.getColumnModel().getColumn(2).setPreferredWidth(220);
        table.getColumnModel().getColumn(3).setPreferredWidth(320);
        table.getColumnModel().getColumn(4).setPreferredWidth(120);
        table.getColumnModel().getColumn(5).setPreferredWidth(130);


        // =====================================================
        // SCROLL PANE (CENTER => bachheko sabai space linchha)
        // =====================================================

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);

        add(scrollPane, BorderLayout.CENTER);


        // =====================================================
        // TABLE ROW SELECTION
        // =====================================================

        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = table.getSelectedRow();

                if (row != -1) {
                    selectedUserId = Integer.parseInt(
                            model.getValueAt(row, 0).toString()
                    );
                }
            }
        });


        // =====================================================
        // SEARCH BUTTON ACTION
        // =====================================================

        btnSearch.addActionListener(e -> {

            String search = txtSearch.getText().trim();

            dao.searchUsers(model, search);
        });


        // =====================================================
        // REFRESH BUTTON ACTION
        // =====================================================

        btnRefresh.addActionListener(e -> {

            txtSearch.setText("");
            selectedUserId = -1;
            table.clearSelection();

            dao.loadUsers(model);
        });


        // =====================================================
        // APPROVE BUTTON ACTION
        // =====================================================

        btnApprove.addActionListener(e -> {

            if (selectedUserId == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a user first.",
                        "No User Selected",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int row = table.getSelectedRow();

            if (row == -1) {
                return;
            }

            String status = model.getValueAt(row, 5).toString();

            // Only Pending users can be approved

            if (!status.equalsIgnoreCase("Pending")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Only Pending users can be approved.",
                        "Invalid Action",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to approve this user?",
                    "Confirm Approval",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }


            // GET USER DETAILS

            String[] userDetails = dao.getUserDetails(selectedUserId);

            if (userDetails == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to get user details.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            String username = userDetails[0];
            String fullName = userDetails[1];
            String email = userDetails[2];


            // APPROVE USER

            boolean success = dao.approveUser(selectedUserId);

            if (success) {

                String subject = "JAVA'S JAVA - Account Approved";

                String message =
                        "Hello " + fullName + ",\n\n" +

                                "Good news!\n\n" +

                                "Your JAVA'S JAVA Cafe POS account has been " +
                                "approved by the administrator.\n\n" +

                                "Username: " + username + "\n\n" +

                                "You can now login to the JAVA'S JAVA Cafe POS " +
                                "system using your registered username and password.\n\n" +

                                "Thank you,\n" +
                                "JAVA'S JAVA\n" +
                                "Cafe POS Management System";

                boolean emailSent = EmailService.sendEmail(email, subject, message);

                if (emailSent) {

                    JOptionPane.showMessageDialog(
                            this,
                            "User approved successfully.\n\n" +
                                    "Approval email sent to:\n" +
                                    email,
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "User approved successfully.\n\n" +
                                    "However, the approval email could not be sent.",
                            "Approval Successful",
                            JOptionPane.WARNING_MESSAGE
                    );
                }

                selectedUserId = -1;
                table.clearSelection();
                dao.loadUsers(model);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to approve user.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });


        // =====================================================
        // REJECT BUTTON ACTION
        // =====================================================

        btnReject.addActionListener(e -> {

            if (selectedUserId == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a user first.",
                        "No User Selected",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int row = table.getSelectedRow();

            if (row == -1) {
                return;
            }

            String status = model.getValueAt(row, 5).toString();

            // Only Pending users can be rejected

            if (!status.equalsIgnoreCase("Pending")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Only Pending users can be rejected.",
                        "Invalid Action",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to reject this user?",
                    "Confirm Rejection",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }


            // GET USER DETAILS

            String[] userDetails = dao.getUserDetails(selectedUserId);

            if (userDetails == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to get user details.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            String username = userDetails[0];
            String fullName = userDetails[1];
            String email = userDetails[2];


            // REJECT USER

            boolean success = dao.rejectUser(selectedUserId);

            if (success) {

                String subject = "JAVA'S JAVA - Registration Update";

                String message =
                        "Hello " + fullName + ",\n\n" +

                                "Thank you for registering with " +
                                "JAVA'S JAVA Cafe POS.\n\n" +

                                "Unfortunately, your registration request " +
                                "has been rejected by the administrator.\n\n" +

                                "Username: " + username + "\n\n" +

                                "If you believe this was a mistake, please " +
                                "contact the cafe administrator.\n\n" +

                                "Thank you,\n" +
                                "JAVA'S JAVA\n" +
                                "Cafe POS Management System";

                boolean emailSent = EmailService.sendEmail(email, subject, message);

                if (emailSent) {

                    JOptionPane.showMessageDialog(
                            this,
                            "User rejected successfully.\n\n" +
                                    "Notification email sent to:\n" +
                                    email,
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "User rejected successfully.\n\n" +
                                    "However, the notification email could not be sent.",
                            "Rejection Successful",
                            JOptionPane.WARNING_MESSAGE
                    );
                }

                selectedUserId = -1;
                table.clearSelection();
                dao.loadUsers(model);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to reject user.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}