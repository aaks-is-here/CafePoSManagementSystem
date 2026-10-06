package ui;

import components.RoundedButton;
import dao.MenuDAO;
import dao.OrderDAO;
import model.MenuItem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CashierDashboard extends JFrame {

    private JPanel menuPanel;
    private JScrollPane menuScroll;

    private JTable cartTable;
    private DefaultTableModel cartModel;

    private JTextField customerField;
    private JTextField discountField;

    private JLabel subtotalLabel;
    private JLabel vatLabel;
    private JLabel totalLabel;

    private static final double VAT_RATE = 0.13;

    // Menu card ko minimum width ra gap (column count yesai bata nikalinchha)
    private static final int CARD_MIN_WIDTH = 230;
    private static final int CARD_GAP = 18;

    private MenuDAO menuDAO;
    private OrderDAO orderDAO;

    private final Color DARK_BROWN = new Color(45, 33, 25);
    private final Color ORANGE = new Color(205, 133, 63);
    private final Color BACKGROUND = new Color(245, 245, 245);

    public CashierDashboard() {

        menuDAO = new MenuDAO();
        orderDAO = new OrderDAO();

        setTitle("JAVA'S JAVA - Cashier POS");

        // FULL SCREEN / MAXIMIZED
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(true);
        setMinimumSize(new Dimension(1100, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND);
        setContentPane(mainPanel);

        mainPanel.add(createTopBar(), BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(BACKGROUND);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Left menu => bachheko sabai space, Right order panel => fixed width
        centerPanel.add(createMenuSection(), BorderLayout.CENTER);
        centerPanel.add(createOrderSection(), BorderLayout.EAST);

        // Initial menu load
        loadMenuByCategory("All");
    }


    // =========================================================
    // TOP BAR
    // =========================================================

    private JPanel createTopBar() {

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(DARK_BROWN);
        topBar.setPreferredSize(new Dimension(0, 85));
        topBar.setBorder(new EmptyBorder(0, 30, 0, 30));

        // ---------------- LEFT: LOGO ----------------

        JPanel logoPanel = new JPanel();
        logoPanel.setOpaque(false);
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        logoPanel.add(Box.createVerticalGlue());

        JLabel logo = new JLabel("JAVA'S JAVA");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        logo.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("CAFE POS");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(ORANGE);

        logoPanel.add(logo);
        logoPanel.add(subtitle);
        logoPanel.add(Box.createVerticalGlue());

        topBar.add(logoPanel, BorderLayout.WEST);

        // ---------------- RIGHT: CASHIER INFO + LOGOUT ----------------

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 25, 23));
        rightPanel.setOpaque(false);

        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));

        JLabel cashierLabel = new JLabel("Cashier");
        cashierLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        cashierLabel.setForeground(Color.WHITE);

        // Aaja ko real date (pahile hardcoded "27 Sep 2026" thiyo)
        JLabel dateLabel = new JLabel(
                LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy"))
        );
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        dateLabel.setForeground(new Color(210, 210, 210));

        info.add(cashierLabel);
        info.add(dateLabel);

        RoundedButton logoutButton = new RoundedButton("LOGOUT");
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        logoutButton.setPreferredSize(new Dimension(130, 40));
        logoutButton.addActionListener(e -> dispose());

        rightPanel.add(info);
        rightPanel.add(logoutButton);

        topBar.add(rightPanel, BorderLayout.EAST);

        return topBar;
    }


    // =========================================================
    // LEFT: MENU SECTION
    // =========================================================

    private JPanel createMenuSection() {

        JPanel leftPanel = new JPanel(new BorderLayout(0, 15));
        leftPanel.setBackground(BACKGROUND);
        leftPanel.setBorder(new EmptyBorder(25, 30, 25, 30));

        // ---------------- TITLE + CATEGORY BUTTONS ----------------

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel menuTitle = new JLabel("Menu");
        menuTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        menuTitle.setForeground(DARK_BROWN);
        menuTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(menuTitle);
        header.add(Box.createVerticalStrut(12));

        JPanel categoryRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        categoryRow.setOpaque(false);
        categoryRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] categories = {
                "All",
                "Coffee",
                "Tea",
                "Cold Drinks",
                "Dessert",
                "Snacks"
        };

        for (String category : categories) {

            RoundedButton button = new RoundedButton(category);

            // Pahile 105px thiyo, "Cold Drinks" katieko thiyo
            button.setFont(new Font("Segoe UI", Font.BOLD, 14));
            button.setPreferredSize(new Dimension(150, 40));

            button.addActionListener(e -> loadMenuByCategory(category));

            categoryRow.add(button);
            categoryRow.add(Box.createHorizontalStrut(12));
        }

        header.add(categoryRow);

        leftPanel.add(header, BorderLayout.NORTH);

        // ---------------- MENU CARDS (scrollable, auto columns) ----------------

        menuPanel = new JPanel(new GridLayout(0, 3, CARD_GAP, CARD_GAP));
        menuPanel.setBackground(BACKGROUND);

        ScrollablePanel wrapper = new ScrollablePanel(new BorderLayout());
        wrapper.setBackground(BACKGROUND);
        wrapper.add(menuPanel, BorderLayout.NORTH);

        menuScroll = new JScrollPane(
                wrapper,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER
        );
        menuScroll.setBorder(null);
        menuScroll.getViewport().setBackground(BACKGROUND);
        menuScroll.getVerticalScrollBar().setUnitIncrement(24);

        // Window size change huda columns pheri hisab garne
        menuScroll.getViewport().addComponentListener(
                new java.awt.event.ComponentAdapter() {
                    @Override
                    public void componentResized(java.awt.event.ComponentEvent e) {
                        updateMenuColumns();
                    }
                }
        );

        leftPanel.add(menuScroll, BorderLayout.CENTER);

        return leftPanel;
    }


    // =========================================================
    // AUTO COLUMN COUNT
    // =========================================================

    private void updateMenuColumns() {

        int width = menuScroll.getViewport().getWidth();

        int columns = Math.max(
                1,
                (width + CARD_GAP) / (CARD_MIN_WIDTH + CARD_GAP)
        );

        GridLayout layout = (GridLayout) menuPanel.getLayout();

        if (layout.getColumns() != columns) {

            layout.setColumns(columns);
            layout.setRows(0);

            menuPanel.revalidate();
            menuPanel.repaint();
        }
    }


    // =========================================================
    // RIGHT: ORDER SECTION
    // =========================================================

    private JPanel createOrderSection() {

        JPanel orderPanel = new JPanel(new BorderLayout(0, 15));
        orderPanel.setPreferredSize(new Dimension(500, 0));
        orderPanel.setBackground(Color.WHITE);
        orderPanel.setBorder(new EmptyBorder(25, 30, 25, 30));


        // ---------------- TOP: TITLE + CUSTOMER ----------------

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        JLabel orderTitle = new JLabel("Current Order");
        orderTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        orderTitle.setForeground(DARK_BROWN);
        orderTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel customerLabel = new JLabel("Customer Name");
        customerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        customerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        customerField = new JTextField();
        customerField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        customerField.setAlignmentX(Component.LEFT_ALIGNMENT);
        customerField.setPreferredSize(new Dimension(0, 40));
        customerField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        customerField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(210, 210, 210)),
                        new EmptyBorder(5, 10, 5, 10)
                )
        );

        top.add(orderTitle);
        top.add(Box.createVerticalStrut(15));
        top.add(customerLabel);
        top.add(Box.createVerticalStrut(5));
        top.add(customerField);

        orderPanel.add(top, BorderLayout.NORTH);


        // ---------------- CENTER: CART TABLE ----------------

        String[] columns = {
                "Menu ID",
                "Item",
                "Qty",
                "Price",
                "Subtotal"
        };

        cartModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        cartTable = new JTable(cartModel);

        cartTable.setRowHeight(36);
        cartTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cartTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        cartTable.setFillsViewportHeight(true);
        cartTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        cartTable.getTableHeader().setBackground(DARK_BROWN);
        cartTable.getTableHeader().setForeground(Color.WHITE);
        cartTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        cartTable.getTableHeader().setPreferredSize(new Dimension(0, 36));
        cartTable.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < cartTable.getColumnCount(); i++) {
            cartTable.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        cartTable.getColumnModel().getColumn(0).setPreferredWidth(70);
        cartTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        cartTable.getColumnModel().getColumn(2).setPreferredWidth(50);
        cartTable.getColumnModel().getColumn(3).setPreferredWidth(90);
        cartTable.getColumnModel().getColumn(4).setPreferredWidth(100);

        JScrollPane cartScroll = new JScrollPane(cartTable);
        cartScroll.getViewport().setBackground(new Color(238, 238, 238));
        cartScroll.setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210)));

        orderPanel.add(cartScroll, BorderLayout.CENTER);


        // ---------------- BOTTOM: REMOVE + TOTALS + BUTTONS ----------------

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));

        // REMOVE BUTTON
        JPanel removeRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        removeRow.setOpaque(false);
        removeRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        RoundedButton removeButton = new RoundedButton("REMOVE ITEM");
        removeButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        removeButton.setPreferredSize(new Dimension(170, 40));
        removeButton.addActionListener(e -> removeSelectedItem());

        removeRow.add(removeButton);

        bottom.add(removeRow);
        bottom.add(Box.createVerticalStrut(10));

        // TOTALS
        JPanel totals = new JPanel(new GridBagLayout());
        totals.setOpaque(false);
        totals.setAlignmentX(Component.LEFT_ALIGNMENT);

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 15);
        Font valueFont = new Font("Segoe UI", Font.BOLD, 15);

        JLabel subtotalText = new JLabel("Subtotal:");
        subtotalText.setFont(labelFont);

        subtotalLabel = new JLabel("Rs. 0.00");
        subtotalLabel.setFont(valueFont);

        JLabel discountText = new JLabel("Discount:");
        discountText.setFont(valueFont);

        discountField = new JTextField("0");
        discountField.setFont(labelFont);
        discountField.setHorizontalAlignment(SwingConstants.RIGHT);
        discountField.setPreferredSize(new Dimension(120, 32));

        JLabel vatText = new JLabel("VAT (13%):");
        vatText.setFont(valueFont);

        vatLabel = new JLabel("Rs. 0.00");
        vatLabel.setFont(valueFont);

        JLabel totalText = new JLabel("TOTAL");
        totalText.setFont(new Font("Segoe UI", Font.BOLD, 22));
        totalText.setForeground(DARK_BROWN);

        totalLabel = new JLabel("Rs. 0.00");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        totalLabel.setForeground(ORANGE);

        addTotalRow(totals, 0, subtotalText, subtotalLabel);
        addTotalRow(totals, 1, discountText, discountField);
        addTotalRow(totals, 2, vatText, vatLabel);
        addTotalRow(totals, 3, totalText, totalLabel);

        bottom.add(totals);
        bottom.add(Box.createVerticalStrut(20));

        // CLEAR + PLACE ORDER
        JPanel buttonRow = new JPanel(new GridLayout(1, 2, 15, 0));
        buttonRow.setOpaque(false);
        buttonRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonRow.setPreferredSize(new Dimension(0, 52));
        buttonRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));

        RoundedButton clearButton = new RoundedButton("CLEAR");
        clearButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        clearButton.addActionListener(e -> clearOrder());

        RoundedButton placeOrderButton = new RoundedButton("PLACE ORDER");
        placeOrderButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        placeOrderButton.addActionListener(e -> placeOrder());

        buttonRow.add(clearButton);
        buttonRow.add(placeOrderButton);

        bottom.add(buttonRow);

        orderPanel.add(bottom, BorderLayout.SOUTH);


        // ---------------- DISCOUNT LISTENER ----------------

        discountField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

                    public void insertUpdate(javax.swing.event.DocumentEvent e) {
                        calculateTotal();
                    }

                    public void removeUpdate(javax.swing.event.DocumentEvent e) {
                        calculateTotal();
                    }

                    public void changedUpdate(javax.swing.event.DocumentEvent e) {
                        calculateTotal();
                    }
                }
        );

        return orderPanel;
    }


    // =========================================================
    // TOTAL ROW HELPER
    // =========================================================

    private void addTotalRow(JPanel panel, int row, JComponent left, JComponent right) {

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = row;
        gbc.insets = new Insets(6, 0, 6, 0);

        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(left, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(right, gbc);
    }


    // =========================================================
    // LOAD MENU BY CATEGORY
    // =========================================================

    private void loadMenuByCategory(String category) {

        // Purano menu cards remove garne
        menuPanel.removeAll();

        // Database bata available items lyaune
        List<MenuItem> items = menuDAO.getAvailableMenuItems();

        for (MenuItem item : items) {

            // All => sabai item, natra matching category matra
            if (category.equals("All")
                    || item.getCategory().equalsIgnoreCase(category)) {

                addMenuItem(
                        item.getId(),
                        item.getItemName(),
                        item.getPrice(),
                        item.getCategory()
                );
            }
        }

        updateMenuColumns();

        menuPanel.revalidate();
        menuPanel.repaint();
    }


    // =========================================================
    // MENU ITEM CARD
    // =========================================================

    private void addMenuItem(
            int menuId,
            String itemName,
            double price,
            String category) {

        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(CARD_MIN_WIDTH, 210));
        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(225, 225, 225)),
                        new EmptyBorder(15, 18, 15, 18)
                )
        );

        // ---------------- ICON ----------------

        JLabel icon = new JLabel("☕");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 44));
        icon.setHorizontalAlignment(SwingConstants.LEFT);

        card.add(icon, BorderLayout.NORTH);

        // ---------------- NAME + CATEGORY ----------------

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        JLabel name = new JLabel(itemName);
        name.setFont(new Font("Segoe UI", Font.BOLD, 17));
        name.setForeground(DARK_BROWN);
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel categoryLabel = new JLabel(category);
        categoryLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        categoryLabel.setForeground(new Color(135, 128, 122));
        categoryLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        textPanel.add(Box.createVerticalGlue());
        textPanel.add(name);
        textPanel.add(categoryLabel);

        card.add(textPanel, BorderLayout.CENTER);

        // ---------------- PRICE + ADD BUTTON ----------------

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);

        JLabel priceLabel = new JLabel(String.format("Rs. %.2f", price));
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        priceLabel.setForeground(ORANGE);

        RoundedButton addButton = new RoundedButton("ADD");
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        addButton.setPreferredSize(new Dimension(90, 36));

        addButton.addActionListener(
                e -> addToCart(menuId, itemName, price)
        );

        bottom.add(priceLabel, BorderLayout.WEST);
        bottom.add(addButton, BorderLayout.EAST);

        card.add(bottom, BorderLayout.SOUTH);

        menuPanel.add(card);
    }


    // =========================================================
    // ADD TO CART
    // =========================================================

    private void addToCart(
            int menuId,
            String itemName,
            double price) {

        for (int i = 0; i < cartModel.getRowCount(); i++) {

            int existingMenuId = Integer.parseInt(
                    cartModel.getValueAt(i, 0).toString()
            );

            if (existingMenuId == menuId) {

                int quantity = Integer.parseInt(
                        cartModel.getValueAt(i, 2).toString()
                );

                quantity++;

                double subtotal = quantity * price;

                cartModel.setValueAt(quantity, i, 2);

                cartModel.setValueAt(
                        String.format("Rs. %.2f", price),
                        i,
                        3
                );

                cartModel.setValueAt(
                        String.format("Rs. %.2f", subtotal),
                        i,
                        4
                );

                calculateTotal();

                return;
            }
        }

        cartModel.addRow(
                new Object[]{
                        menuId,
                        itemName,
                        1,
                        String.format("Rs. %.2f", price),
                        String.format("Rs. %.2f", price)
                }
        );

        calculateTotal();
    }


    // =========================================================
    // CALCULATE TOTAL
    // =========================================================

    private void calculateTotal() {

        double subtotal = 0;

        for (int i = 0; i < cartModel.getRowCount(); i++) {

            String value = cartModel
                    .getValueAt(i, 4)
                    .toString()
                    .replace("Rs.", "")
                    .trim();

            try {
                subtotal += Double.parseDouble(value);
            } catch (Exception ignored) {
            }
        }

        double discount = 0;

        try {

            discount = Double.parseDouble(
                    discountField.getText().trim()
            );

            if (discount < 0) {
                discount = 0;
            }

        } catch (Exception ignored) {
        }

        double taxableAmount = subtotal - discount;

        if (taxableAmount < 0) {
            taxableAmount = 0;
        }

        double vat = taxableAmount * VAT_RATE;

        double total = taxableAmount + vat;

        subtotalLabel.setText(String.format("Rs. %.2f", subtotal));
        vatLabel.setText(String.format("Rs. %.2f", vat));
        totalLabel.setText(String.format("Rs. %.2f", total));
    }


    // =========================================================
    // REMOVE ITEM
    // =========================================================

    private void removeSelectedItem() {

        int selectedRow = cartTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an item to remove.",
                    "Remove Item",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        cartModel.removeRow(selectedRow);

        calculateTotal();
    }


    // =========================================================
    // CLEAR ORDER
    // =========================================================

    private void clearOrder() {

        cartModel.setRowCount(0);

        customerField.setText("");

        discountField.setText("0");

        calculateTotal();
    }


    // =========================================================
    // PLACE ORDER
    // =========================================================

    private void placeOrder() {

        // Cart empty check
        if (cartModel.getRowCount() == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please add items to the order.",
                    "Empty Order",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Customer name
        String customerName = customerField.getText().trim();

        if (customerName.isEmpty()) {
            customerName = "Walk-in Customer";
        }

        // Get total amount
        double totalAmount = 0;

        try {

            totalAmount = Double.parseDouble(
                    totalLabel.getText().replace("Rs.", "").trim()
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid total amount.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }


        // ---------------- OPEN PAYMENT DIALOG ----------------

        PaymentDialog paymentDialog = new PaymentDialog(this, totalAmount);

        paymentDialog.setVisible(true);


        // ---------------- AFTER PAYMENT CONFIRMATION ----------------

        if (paymentDialog.isPaymentConfirmed()) {

            // GET SUBTOTAL
            double subtotal = 0;

            try {
                subtotal = Double.parseDouble(
                        subtotalLabel.getText().replace("Rs.", "").trim()
                );
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid subtotal.",
                        "Order Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // GET DISCOUNT
            double discount = 0;

            try {
                discount = Double.parseDouble(
                        discountField.getText().trim()
                );
            } catch (Exception ignored) {
                discount = 0;
            }

            // GET VAT
            double vat = 0;

            try {
                vat = Double.parseDouble(
                        vatLabel.getText().replace("Rs.", "").trim()
                );
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid VAT.",
                        "Order Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // GET TOTAL
            double total = 0;

            try {
                total = Double.parseDouble(
                        totalLabel.getText().replace("Rs.", "").trim()
                );
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid total amount.",
                        "Order Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // SAVE ORDER TO DATABASE
            boolean success = orderDAO.placeOrder(
                    customerName,
                    subtotal,
                    discount,
                    vat,
                    total,
                    cartModel
            );

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Order placed successfully!\n\n"
                                + "Customer: " + customerName + "\n"
                                + "Total: " + String.format("Rs. %.2f", total)
                                + "\n\n"
                                + "Order saved to database.",
                        "Order Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );

                clearOrder();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to save the order. Please try again.",
                        "Order Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }


    // =========================================================
    // SCROLLABLE PANEL (viewport ko width ma fit hune)
    // =========================================================

    private static class ScrollablePanel extends JPanel implements Scrollable {

        ScrollablePanel(LayoutManager layout) {
            super(layout);
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 24;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return Math.max(visibleRect.height - 40, 40);
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }


    // =========================================================
    // MAIN
    // =========================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new CashierDashboard().setVisible(true)
        );
    }
}