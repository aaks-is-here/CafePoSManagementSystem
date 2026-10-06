package ui;

import components.RoundedButton;
import components.RoundedTextField;

import dao.ReportDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReportManagement extends JPanel {

    private JTextField txtFrom;
    private JTextField txtTo;

    private JLabel lblSales;
    private JLabel lblOrders;

    private JTable table;
    private DefaultTableModel model;

    private ReportDAO dao;

    public ReportManagement() {

        dao = new ReportDAO();

        // BorderLayout => panel puri space ma stretch hunchha
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245));
        setBorder(new EmptyBorder(20, 30, 30, 30));


        // ================= TOP SECTION =================

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setOpaque(false);


        // ================= TITLE =================

        JLabel title = new JLabel("Reports");
        title.setFont(new Font("Segoe UI", Font.BOLD, 25));
        title.setForeground(new Color(45, 33, 25));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        topPanel.add(title);
        topPanel.add(Box.createVerticalStrut(15));


        // ================= DATE FILTER + BUTTONS =================

        JPanel filterRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        filterRow.setOpaque(false);
        filterRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel fromLabel = new JLabel("From(YYYY-MM-DD): ");
        fromLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        txtFrom = new JTextField();
        txtFrom.setPreferredSize(new Dimension(150, 38));

        JLabel toLabel = new JLabel("To(YYYY-MM-DD): ");
        toLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        txtTo = new JTextField();
        txtTo.setPreferredSize(new Dimension(150, 38));

        RoundedButton btnGenerate = new RoundedButton("GENERATE");
        btnGenerate.setPreferredSize(new Dimension(130, 38));

        // Pahile 100px thiyo, "REFRESH" katieko thiyo, aba 130px
        RoundedButton btnRefresh = new RoundedButton("REFRESH");
        btnRefresh.setPreferredSize(new Dimension(130, 38));

        filterRow.add(fromLabel);
        filterRow.add(txtFrom);
        filterRow.add(Box.createHorizontalStrut(25));
        filterRow.add(toLabel);
        filterRow.add(txtTo);
        filterRow.add(Box.createHorizontalStrut(25));
        filterRow.add(btnGenerate);
        filterRow.add(Box.createHorizontalStrut(12));
        filterRow.add(btnRefresh);

        topPanel.add(filterRow);
        topPanel.add(Box.createVerticalStrut(25));


        // ================= SUMMARY =================

        JPanel summaryRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        summaryRow.setOpaque(false);
        summaryRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        lblSales = new JLabel("Rs. 0.00");
        lblSales.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblSales.setForeground(new Color(205, 133, 63));

        lblOrders = new JLabel("0");
        lblOrders.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblOrders.setForeground(new Color(205, 133, 63));

        summaryRow.add(createSummaryBlock("Total Sales", lblSales, 300));
        summaryRow.add(createSummaryBlock("Total Orders", lblOrders, 200));

        topPanel.add(summaryRow);
        topPanel.add(Box.createVerticalStrut(25));

        add(topPanel, BorderLayout.NORTH);


        // ================= TABLE =================

        model = new DefaultTableModel(
                new Object[]{
                        "Order ID",
                        "Customer Name",
                        "Order Date",
                        "Total Amount",
                        "Status"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        table.setRowHeight(34);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Row nabhayeko thau pani white bharne
        table.setFillsViewportHeight(true);

        // Window resize huda columns auto stretch hunchha
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        table.setSelectionBackground(new Color(235, 220, 200));
        table.setSelectionForeground(Color.BLACK);


        // ================= TABLE HEADER =================

        table.getTableHeader().setBackground(new Color(45, 33, 25));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setPreferredSize(new Dimension(0, 34));
        table.getTableHeader().setReorderingAllowed(false);


        // ================= CENTER DATA =================

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }


        // ================= SCROLL PANE (CENTER) =================

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.getViewport().setBackground(Color.WHITE);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 210, 210)
                )
        );

        add(scrollPane, BorderLayout.CENTER);


        // ================= BUTTON ACTIONS =================

        btnGenerate.addActionListener(e -> generateReport());

        btnRefresh.addActionListener(e -> {

            txtFrom.setText("");
            txtTo.setText("");

            generateReport();
        });


        // ================= LOAD REPORT =================

        generateReport();
    }


    // ================= SUMMARY BLOCK HELPER =================

    private JPanel createSummaryBlock(String heading, JLabel valueLabel, int width) {

        JPanel block = new JPanel();
        block.setLayout(new BoxLayout(block, BoxLayout.Y_AXIS));
        block.setOpaque(false);
        block.setPreferredSize(new Dimension(width, 65));

        JLabel lblHeading = new JLabel(heading);
        lblHeading.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblHeading.setAlignmentX(Component.LEFT_ALIGNMENT);

        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        block.add(lblHeading);
        block.add(Box.createVerticalStrut(5));
        block.add(valueLabel);

        return block;
    }


    // ================= DATE VALIDATION =================

    private boolean isValidDate(String date) {

        return date.isEmpty() || date.matches("\\d{4}-\\d{2}-\\d{2}");
    }


    // ================= GENERATE REPORT =================

    private void generateReport() {

        String from = txtFrom.getText().trim();
        String to = txtTo.getText().trim();


        // Date format check (SQL ma jane value safe rakhna)
        if (!isValidDate(from) || !isValidDate(to)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter dates in YYYY-MM-DD format.",
                    "Invalid Date",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String condition = "";


        // Both dates entered
        if (!from.isEmpty() && !to.isEmpty()) {

            condition =
                    " AND DATE(order_date) BETWEEN '" +
                            from + "' AND '" +
                            to + "'";
        }

        // Only From date
        else if (!from.isEmpty()) {

            condition =
                    " AND DATE(order_date) >= '" +
                            from + "'";
        }

        // Only To date
        else if (!to.isEmpty()) {

            condition =
                    " AND DATE(order_date) <= '" +
                            to + "'";
        }


        // ================= GET SUMMARY =================

        double totalSales = dao.getTotalSales(condition);

        int totalOrders = dao.getTotalOrders(condition);


        // ================= DISPLAY SUMMARY =================

        lblSales.setText(String.format("Rs. %.2f", totalSales));

        lblOrders.setText(String.valueOf(totalOrders));


        // ================= LOAD TABLE =================

        dao.loadReport(model, condition);
    }
}