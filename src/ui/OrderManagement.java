package ui;

import components.RoundedButton;
import components.RoundedTextField;
import dao.OrderDAO;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class OrderManagement extends JPanel {

    private RoundedTextField txtSearch;

    private JComboBox<String> cmbStatus;

    private RoundedButton btnSearch;
    private RoundedButton btnRefresh;
    private RoundedButton btnView;
    private RoundedButton btnStatus;

    private JTable table;
    private DefaultTableModel model;

    private OrderDAO dao = new OrderDAO();

    private int selectedOrderId = -1;


    // =========================================================
    // COLORS
    // =========================================================

    private final Color BACKGROUND =
            new Color(245, 245, 245);

    private final Color TEXT =
            new Color(45, 45, 45);


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public OrderManagement() {

        /*
         * No null layout.
         * Everything will resize automatically.
         */
        setLayout(new BorderLayout());

        setBackground(BACKGROUND);

        initializeComponents();

        dao.loadOrders(model);
    }


    // =========================================================
    // INITIALIZE COMPONENTS
    // =========================================================

    private void initializeComponents() {

        // =====================================================
        // MAIN PANEL
        // =====================================================

        JPanel mainPanel =
                new JPanel(new BorderLayout(0, 20));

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
                new JLabel("Order Management");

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

        /*
         * This is the important part.
         *
         * NORTH  = Search section
         * CENTER = Table
         * SOUTH  = Buttons
         */

        JPanel contentPanel =
                new JPanel(new BorderLayout(0, 20));

        contentPanel.setBackground(
                BACKGROUND
        );


        // =====================================================
        // FILTER PANEL
        // =====================================================

        JPanel filterPanel =
                new JPanel(
                        new GridBagLayout()
                );

        filterPanel.setBackground(
                BACKGROUND
        );


        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.anchor =
                GridBagConstraints.WEST;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        15
                );


        // =====================================================
        // SEARCH
        // =====================================================

        JLabel lblSearch =
                new JLabel("Search");

        lblSearch.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );


        txtSearch =
                new RoundedTextField(20);

        txtSearch.setPreferredSize(
                new Dimension(
                        320,
                        42
                )
        );


        JPanel searchPanel =
                new JPanel(
                        new BorderLayout(0, 7)
                );

        searchPanel.setBackground(
                BACKGROUND
        );

        searchPanel.add(
                lblSearch,
                BorderLayout.NORTH
        );

        searchPanel.add(
                txtSearch,
                BorderLayout.CENTER
        );


        gbc.gridx = 0;
        gbc.gridy = 0;

        gbc.weightx = 1.0;

        filterPanel.add(
                searchPanel,
                gbc
        );


        // =====================================================
        // STATUS
        // =====================================================

        JLabel lblStatus =
                new JLabel("Status");

        lblStatus.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );


        cmbStatus =
                new JComboBox<>();

        cmbStatus.addItem("All");
        cmbStatus.addItem("Pending");
        cmbStatus.addItem("Preparing");
        cmbStatus.addItem("Completed");
        cmbStatus.addItem("Cancelled");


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


        JPanel statusPanel =
                new JPanel(
                        new BorderLayout(0, 7)
                );

        statusPanel.setBackground(
                BACKGROUND
        );


        statusPanel.add(
                lblStatus,
                BorderLayout.NORTH
        );

        statusPanel.add(
                cmbStatus,
                BorderLayout.CENTER
        );


        gbc.gridx = 1;
        gbc.gridy = 0;

        gbc.weightx = 0.4;


        filterPanel.add(
                statusPanel,
                gbc
        );


        // =====================================================
        // SEARCH BUTTON
        // =====================================================

        btnSearch =
                new RoundedButton("SEARCH");


        btnSearch.setPreferredSize(
                new Dimension(
                        150,
                        43
                )
        );


        gbc.gridx = 2;
        gbc.gridy = 0;

        gbc.weightx = 0;


        filterPanel.add(
                btnSearch,
                gbc
        );


        // =====================================================
        // REFRESH BUTTON
        // =====================================================

        btnRefresh =
                new RoundedButton("REFRESH");


        btnRefresh.setPreferredSize(
                new Dimension(
                        150,
                        43
                )
        );


        gbc.gridx = 3;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        0
                );


        filterPanel.add(
                btnRefresh,
                gbc
        );


        // Add filter section to NORTH
        contentPanel.add(
                filterPanel,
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


        model.addColumn("Order ID");
        model.addColumn("Customer Name");
        model.addColumn("Order Date");
        model.addColumn("Total Amount");


        // =====================================================
        // TABLE
        // =====================================================

        table =
                new JTable(model);


        table.setRowHeight(32);


        table.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );


        table.getTableHeader().setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );


        table.getTableHeader().setPreferredSize(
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
        // CENTER TABLE TEXT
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
        // TABLE COLUMN PREFERRED WIDTH
        // =====================================================

        table.getColumnModel()
                .getColumn(0)
                .setPreferredWidth(130);

        table.getColumnModel()
                .getColumn(1)
                .setPreferredWidth(300);

        table.getColumnModel()
                .getColumn(2)
                .setPreferredWidth(300);

        table.getColumnModel()
                .getColumn(3)
                .setPreferredWidth(220);


        // =====================================================
        // SCROLL PANE
        // =====================================================

        JScrollPane scrollPane =
                new JScrollPane(table);


        scrollPane.getViewport()
                .setBackground(Color.WHITE);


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
         * Therefore it will occupy all
         * remaining available space.
         */
        contentPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // =====================================================
        // BOTTOM BUTTONS
        // =====================================================

        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                20,
                                0
                        )
                );


        bottomPanel.setBackground(
                BACKGROUND
        );


        btnView =
                new RoundedButton(
                        "VIEW DETAILS"
                );


        btnView.setPreferredSize(
                new Dimension(
                        195,
                        45
                )
        );


        btnStatus =
                new RoundedButton(
                        "CHANGE STATUS"
                );


        btnStatus.setPreferredSize(
                new Dimension(
                        210,
                        45
                )
        );


        bottomPanel.add(
                btnView
        );

        bottomPanel.add(
                btnStatus
        );


        /*
         * Buttons are SOUTH of contentPanel.
         */
        contentPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );


        // =====================================================
        // ADD CONTENT TO MAIN PANEL
        // =====================================================

        mainPanel.add(
                contentPanel,
                BorderLayout.CENTER
        );


        // =====================================================
        // ADD MAIN PANEL
        // =====================================================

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

                                    selectedOrderId =
                                            Integer.parseInt(
                                                    model
                                                            .getValueAt(
                                                                    row,
                                                                    0
                                                            )
                                                            .toString()
                                            );
                                }
                            }
                        }
                );


        // =====================================================
        // REFRESH
        // =====================================================

        btnRefresh.addActionListener(
                e -> {

                    dao.loadOrders(model);

                    selectedOrderId = -1;

                    table.clearSelection();
                }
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


                    String status =
                            cmbStatus
                                    .getSelectedItem()
                                    .toString();


                    dao.searchOrders(
                            model,
                            search,
                            status
                    );


                    selectedOrderId = -1;

                    table.clearSelection();
                }
        );


        // =====================================================
        // VIEW DETAILS
        // =====================================================

        btnView.addActionListener(
                e -> {

                    int row =
                            table.getSelectedRow();


                    if (
                            row == -1
                    ) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Please select an order first.",
                                "No Order Selected",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }


                    int orderId =
                            Integer.parseInt(
                                    model
                                            .getValueAt(
                                                    row,
                                                    0
                                            )
                                            .toString()
                            );


                    showOrderDetails(
                            orderId
                    );
                }
        );


        // =====================================================
        // CHANGE STATUS
        // =====================================================

        btnStatus.addActionListener(
                e -> {

                    int row =
                            table.getSelectedRow();


                    if (
                            row == -1
                    ) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Please select an order first.",
                                "No Order Selected",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }


                    int orderId =
                            Integer.parseInt(
                                    model
                                            .getValueAt(
                                                    row,
                                                    0
                                            )
                                            .toString()
                            );


                    String[] statuses = {

                            "Pending",
                            "Preparing",
                            "Completed",
                            "Cancelled"
                    };


                    String currentStatus =
                            "Pending";


                    String newStatus =
                            (String)
                                    JOptionPane.showInputDialog(
                                            this,
                                            "Select new status:",
                                            "Change Order Status",
                                            JOptionPane.QUESTION_MESSAGE,
                                            null,
                                            statuses,
                                            currentStatus
                                    );


                    if (
                            newStatus == null
                    ) {

                        return;
                    }


                    dao.updateOrderStatus(
                            orderId,
                            newStatus
                    );


                    JOptionPane.showMessageDialog(
                            this,
                            "Order status updated successfully.",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );


                    String search =
                            txtSearch
                                    .getText()
                                    .trim();


                    String status =
                            cmbStatus
                                    .getSelectedItem()
                                    .toString();


                    dao.searchOrders(
                            model,
                            search,
                            status
                    );


                    selectedOrderId = -1;

                    table.clearSelection();
                }
        );
    }


    // =========================================================
    // ORDER DETAILS
    // =========================================================

    private void showOrderDetails(
            int orderId
    ) {

        DefaultTableModel detailModel =
                new DefaultTableModel() {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {

                        return false;
                    }
                };


        detailModel.addColumn("Menu ID");
        detailModel.addColumn("Quantity");
        detailModel.addColumn("Price");
        detailModel.addColumn("Subtotal");


        JTable detailTable =
                new JTable(detailModel);


        detailTable.setRowHeight(30);


        detailTable.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );


        detailTable.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                14
                        )
                );


        detailTable.setBackground(
                Color.WHITE
        );


        detailTable.setForeground(
                Color.BLACK
        );


        detailTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS
        );


        DefaultTableCellRenderer center =
                new DefaultTableCellRenderer();


        center.setHorizontalAlignment(
                SwingConstants.CENTER
        );


        for (
                int i = 0;
                i < detailTable.getColumnCount();
                i++
        ) {

            detailTable.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(center);
        }


        JScrollPane scrollPane =
                new JScrollPane(
                        detailTable
                );


        // =====================================================
        // DIALOG
        // =====================================================

        JDialog dialog =
                new JDialog(
                        SwingUtilities
                                .getWindowAncestor(this),
                        "Order Details",
                        Dialog.ModalityType.APPLICATION_MODAL
                );


        dialog.setSize(
                700,
                450
        );


        dialog.setMinimumSize(
                new Dimension(
                        600,
                        400
                )
        );


        dialog.setLocationRelativeTo(
                this
        );


        dialog.setLayout(
                new BorderLayout(
                        10,
                        10
                )
        );


        dialog.getContentPane()
                .setBackground(
                        Color.WHITE
                );


        // =====================================================
        // TITLE
        // =====================================================

        JLabel title =
                new JLabel(
                        "Order Details - Order #"
                                + orderId
                );


        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );


        title.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        15,
                        10,
                        15
                )
        );


        dialog.add(
                title,
                BorderLayout.NORTH
        );


        dialog.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // =====================================================
        // CLOSE BUTTON
        // =====================================================

        JButton btnClose =
                new JButton(
                        "CLOSE"
                );


        btnClose.setPreferredSize(
                new Dimension(
                        100,
                        35
                )
        );


        btnClose.addActionListener(
                e -> dialog.dispose()
        );


        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER
                        )
                );


        bottomPanel.setBackground(
                Color.WHITE
        );


        bottomPanel.add(
                btnClose
        );


        dialog.add(
                bottomPanel,
                BorderLayout.SOUTH
        );


        // =====================================================
        // LOAD DATA
        // =====================================================

        dao.loadOrderItems(
                detailModel,
                orderId
        );


        dialog.setVisible(
                true
        );
    }
}