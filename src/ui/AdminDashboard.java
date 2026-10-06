package ui;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AdminDashboard extends JFrame {

    private JPanel sidebar;
    private JPanel header;
    private JPanel content;

    // =========================================================
    // COLORS
    // =========================================================

    private final Color DARK_BROWN = new Color(45, 33, 25);
    private final Color DARKER_BROWN = new Color(38, 28, 22);
    private final Color ORANGE = new Color(205, 133, 63);
    private final Color BACKGROUND = new Color(247, 244, 240);
    private final Color TEXT = new Color(55, 45, 38);
    private final Color MUTED = new Color(135, 128, 122);
    private final Color BORDER_COLOR = new Color(232, 226, 220);
    private final Color GREEN = new Color(70, 140, 85);


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public AdminDashboard() {

        setTitle("JAVA'S JAVA - Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // FULL SCREEN / MAXIMIZED
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(true);

        // Window sano huda pani layout na bigriyos
        setMinimumSize(new Dimension(1000, 650));

        setLayout(new BorderLayout());

        createSidebar();

        JPanel mainArea = new JPanel(new BorderLayout());
        mainArea.setBackground(BACKGROUND);

        createHeader();
        mainArea.add(header, BorderLayout.NORTH);

        content = new JPanel(new BorderLayout());
        content.setBackground(BACKGROUND);
        mainArea.add(content, BorderLayout.CENTER);

        add(mainArea, BorderLayout.CENTER);

        showDashboard();

        setVisible(true);
    }


    // =========================================================
    // SIDEBAR
    // =========================================================

    private void createSidebar() {

        sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(DARK_BROWN);
        sidebar.setPreferredSize(new Dimension(225, 0));


        // ---------------- TOP SIDEBAR ----------------

        JPanel topPanel = new JPanel();
        topPanel.setBackground(DARK_BROWN);
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(new EmptyBorder(28, 18, 10, 18));

        JLabel logo = new JLabel("JAVA'S JAVA");
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 23));
        logo.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("CAFE MANAGEMENT");
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 9));
        subtitle.setForeground(ORANGE);

        JSeparator separator = new JSeparator();
        separator.setAlignmentX(Component.LEFT_ALIGNMENT);
        separator.setForeground(new Color(90, 70, 58));


        // ---------------- PROFILE ----------------

        JPanel profilePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        profilePanel.setBackground(DARK_BROWN);
        profilePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        profilePanel.setBorder(new EmptyBorder(15, 0, 15, 0));

        JLabel profile = new JLabel("A");
        profile.setHorizontalAlignment(SwingConstants.CENTER);
        profile.setFont(new Font("Segoe UI", Font.BOLD, 18));
        profile.setForeground(Color.WHITE);
        profile.setBackground(ORANGE);
        profile.setOpaque(true);
        profile.setPreferredSize(new Dimension(42, 42));

        JPanel profileText = new JPanel();
        profileText.setBackground(DARK_BROWN);
        profileText.setLayout(new BoxLayout(profileText, BoxLayout.Y_AXIS));

        JLabel adminName = new JLabel("Administrator");
        adminName.setFont(new Font("Segoe UI", Font.BOLD, 13));
        adminName.setForeground(Color.WHITE);

        JLabel adminRole = new JLabel("System Admin");
        adminRole.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        adminRole.setForeground(new Color(190, 180, 172));

        profileText.add(adminName);
        profileText.add(adminRole);

        profilePanel.add(profile);
        profilePanel.add(profileText);

        topPanel.add(logo);
        topPanel.add(Box.createVerticalStrut(3));
        topPanel.add(subtitle);
        topPanel.add(Box.createVerticalStrut(20));
        topPanel.add(separator);
        topPanel.add(profilePanel);

        sidebar.add(topPanel, BorderLayout.NORTH);


        // ---------------- NAVIGATION ----------------

        JPanel navigation = new JPanel();
        navigation.setBackground(DARK_BROWN);
        navigation.setLayout(new BoxLayout(navigation, BoxLayout.Y_AXIS));
        navigation.setBorder(new EmptyBorder(0, 18, 10, 18));

        String[] menus = {
                "Dashboard",
                "Menu",
                "Orders",
                "Inventory",
                "Customers",
                "Employees",
                "UserManagement",
                "Reports"
        };

        for (String menuName : menus) {
            navigation.add(createMenuButton(menuName));
            navigation.add(Box.createVerticalStrut(6));
        }

        sidebar.add(navigation, BorderLayout.CENTER);


        // ---------------- LOGOUT ----------------

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(DARK_BROWN);
        bottomPanel.setBorder(new EmptyBorder(10, 18, 18, 18));
        bottomPanel.add(createLogoutButton(), BorderLayout.CENTER);

        sidebar.add(bottomPanel, BorderLayout.SOUTH);

        add(sidebar, BorderLayout.WEST);
    }


    // =========================================================
    // MENU BUTTON
    // =========================================================

    private JButton createMenuButton(String menuName) {

        JButton button = new JButton(menuName);

        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        button.setPreferredSize(new Dimension(190, 42));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Dashboard active
        if (menuName.equals("Dashboard")) {
            button.setBackground(ORANGE);
        } else {
            button.setBackground(DARK_BROWN);
        }

        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(new EmptyBorder(0, 15, 0, 0));
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));


        // HOVER

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (!menuName.equals("Dashboard")) {
                    button.setBackground(new Color(65, 48, 38));
                }
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                if (!menuName.equals("Dashboard")) {
                    button.setBackground(DARK_BROWN);
                }
            }
        });


        // ACTION

        button.addActionListener(e -> {

            switch (menuName) {

                case "Dashboard":
                    showDashboard();
                    break;

                case "Menu":
                    showPanel(new MenuManagement());
                    break;

                case "Orders":
                    showPanel(new OrderManagement());
                    break;

                case "Inventory":
                    showPanel(new InventoryManagement());
                    break;

                case "Customers":
                    showPanel(new CustomerManagement());
                    break;

                case "Employees":
                    showPanel(new EmployeeManagement());
                    break;

                case "UserManagement":
                    showPanel(new UserManagement());
                    break;

                case "Reports":
                    showPanel(new ReportManagement());
                    break;
            }
        });

        return button;
    }


    // =========================================================
    // LOGOUT BUTTON
    // =========================================================

    private JButton createLogoutButton() {

        JButton logout = new JButton("Logout");

        logout.setPreferredSize(new Dimension(190, 42));
        logout.setBackground(DARKER_BROWN);
        logout.setForeground(new Color(220, 210, 205));
        logout.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        logout.setHorizontalAlignment(SwingConstants.LEFT);
        logout.setBorder(new EmptyBorder(0, 15, 0, 0));
        logout.setBorderPainted(false);
        logout.setFocusPainted(false);
        logout.setCursor(new Cursor(Cursor.HAND_CURSOR));

        logout.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                dispose();
                new LoginForm();
            }
        });

        return logout;
    }


    // =========================================================
    // HEADER
    // =========================================================

    private void createHeader() {

        header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(new EmptyBorder(0, 35, 0, 30));
        header.setPreferredSize(new Dimension(0, 75));

        JLabel headerTitle = new JLabel("Dashboard");
        headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerTitle.setForeground(TEXT);
        header.add(headerTitle, BorderLayout.WEST);

        JLabel dateTime = new JLabel();
        dateTime.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        dateTime.setForeground(MUTED);
        dateTime.setHorizontalAlignment(SwingConstants.RIGHT);
        header.add(dateTime, BorderLayout.EAST);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMM yyyy   HH:mm:ss");

        // Pahilo patak turuntai time dekhauna
        dateTime.setText(LocalDateTime.now().format(formatter));

        Timer timer = new Timer(1000, e ->
                dateTime.setText(LocalDateTime.now().format(formatter))
        );

        timer.start();
    }


    // =========================================================
    // DASHBOARD (BIGGER + RESPONSIVE)
    // =========================================================

    private void showDashboard() {

        content.removeAll();
        content.setLayout(new BorderLayout());

        JPanel dashboard = new JPanel(new BorderLayout(0, 25));
        dashboard.setBackground(BACKGROUND);
        dashboard.setBorder(new EmptyBorder(30, 40, 30, 40));


        // ---------------- TOP SECTION ----------------

        JPanel topSection = new JPanel();
        topSection.setBackground(BACKGROUND);
        topSection.setLayout(new BoxLayout(topSection, BoxLayout.Y_AXIS));

        JLabel welcome = new JLabel("Welcome back, Administrator");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcome.setForeground(TEXT);
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel("Here's today's overview of JAVA'S JAVA.");
        description.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        description.setForeground(MUTED);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        topSection.add(welcome);
        topSection.add(Box.createVerticalStrut(5));
        topSection.add(description);
        topSection.add(Box.createVerticalStrut(25));


        // ---------------- STAT CARDS ----------------

        JPanel stats = new JPanel(new GridLayout(1, 4, 25, 0));
        stats.setBackground(BACKGROUND);
        stats.setAlignmentX(Component.LEFT_ALIGNMENT);
        stats.setPreferredSize(new Dimension(0, 150));
        stats.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        stats.add(createStatCard("TODAY'S SALES", "Rs. 15,000", "Revenue generated today", ORANGE));
        stats.add(createStatCard("TOTAL ORDERS", "32", "Orders received today", ORANGE));
        stats.add(createStatCard("CUSTOMERS", "18", "Customers served today", TEXT));
        stats.add(createStatCard("LOW STOCK", "5", "Items need restocking", new Color(190, 70, 60)));

        topSection.add(stats);

        dashboard.add(topSection, BorderLayout.NORTH);


        // ---------------- MIDDLE SECTION ----------------
        // Sales chart ~60%, Recent orders ~40% (window anusar stretch)

        JPanel middle = new JPanel(new GridBagLayout());
        middle.setBackground(BACKGROUND);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1;

        gbc.gridx = 0;
        gbc.weightx = 0.6;
        gbc.insets = new Insets(0, 0, 0, 12);
        middle.add(createSalesPanel(), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.4;
        gbc.insets = new Insets(0, 12, 0, 0);
        middle.add(createRecentOrdersPanel(), gbc);

        dashboard.add(middle, BorderLayout.CENTER);


        // ---------------- BOTTOM MESSAGE ----------------

        dashboard.add(createBottomMessage(), BorderLayout.SOUTH);

        content.add(dashboard, BorderLayout.CENTER);

        content.revalidate();
        content.repaint();
    }


    // =========================================================
    // CARD BORDER HELPER
    // =========================================================

    private Border cardBorder(int top, int left, int bottom, int right) {

        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                new EmptyBorder(top, left, bottom, right)
        );
    }


    // =========================================================
    // STAT CARD
    // =========================================================

    private JPanel createStatCard(
            String title,
            String value,
            String description,
            Color valueColor
    ) {

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(cardBorder(20, 25, 18, 25));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        titleLabel.setForeground(MUTED);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 38));
        valueLabel.setForeground(valueColor);
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descriptionLabel = new JLabel(description);
        descriptionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descriptionLabel.setForeground(MUTED);
        descriptionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(valueLabel);
        card.add(Box.createVerticalGlue());
        card.add(descriptionLabel);

        return card;
    }


    // =========================================================
    // SALES PANEL
    // =========================================================

    private JPanel createSalesPanel() {

        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(cardBorder(25, 30, 20, 30));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(Color.WHITE);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Sales Overview");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT);

        JLabel subtitle = new JLabel("Weekly sales performance");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(MUTED);

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(3));
        titlePanel.add(subtitle);

        panel.add(titlePanel, BorderLayout.NORTH);

        // Demo data (Rs.) - pachhi database bata replace garna milchha
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        int[] values = {6500, 13500, 8500, 12500, 14500, 11500, 9500};

        panel.add(new BarChart(days, values), BorderLayout.CENTER);

        return panel;
    }


    // =========================================================
    // BAR CHART (window size anusar scale hunchha)
    // =========================================================

    private class BarChart extends JPanel {

        private final String[] days;
        private final int[] values;

        BarChart(String[] days, int[] values) {
            this.days = days;
            this.values = values;
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(300, 250));
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            int labelHeight = 30;
            int topPad = 28;
            int chartHeight = h - labelHeight - topPad;

            if (chartHeight <= 0 || values.length == 0) {
                g2.dispose();
                return;
            }

            int max = 1;
            for (int v : values) {
                max = Math.max(max, v);
            }

            // Grid lines
            g2.setColor(new Color(240, 235, 230));
            for (int i = 0; i <= 4; i++) {
                int y = topPad + chartHeight - (chartHeight * i / 4);
                g2.drawLine(0, y, w, y);
            }

            int slot = w / values.length;
            int barWidth = Math.min(80, (int) (slot * 0.55));

            Font valueFont = new Font("Segoe UI", Font.BOLD, 13);
            Font dayFont = new Font("Segoe UI", Font.PLAIN, 14);

            for (int i = 0; i < values.length; i++) {

                int barHeight = (int) ((values[i] / (double) max) * chartHeight);
                int x = i * slot + (slot - barWidth) / 2;
                int y = topPad + chartHeight - barHeight;

                // Bar
                g2.setColor(ORANGE);
                g2.fillRoundRect(x, y, barWidth, barHeight, 10, 10);

                // Value above bar
                String valueText = String.format("%.1fk", values[i] / 1000.0);
                g2.setFont(valueFont);
                g2.setColor(TEXT);
                FontMetrics vfm = g2.getFontMetrics();
                g2.drawString(valueText,
                        x + (barWidth - vfm.stringWidth(valueText)) / 2,
                        y - 6);

                // Day label
                g2.setFont(dayFont);
                g2.setColor(MUTED);
                FontMetrics dfm = g2.getFontMetrics();
                g2.drawString(days[i],
                        i * slot + (slot - dfm.stringWidth(days[i])) / 2,
                        h - 8);
            }

            g2.dispose();
        }
    }


    // =========================================================
    // RECENT ORDERS
    // =========================================================

    private JPanel createRecentOrdersPanel() {

        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(cardBorder(25, 30, 20, 30));

        JLabel title = new JLabel("Recent Orders");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT);

        panel.add(title, BorderLayout.NORTH);

        JPanel table = new JPanel(new BorderLayout());
        table.setBackground(Color.WHITE);
        table.setBorder(new EmptyBorder(10, 0, 0, 0));

        // Column heading
        JPanel heading = createOrderRow("ORDER", "CUSTOMER", "AMOUNT", "STATUS", true);
        table.add(heading, BorderLayout.NORTH);

        // Rows (height window anusar barabar bhagma)
        JPanel rows = new JPanel(new GridLayout(5, 1));
        rows.setBackground(Color.WHITE);

        rows.add(createOrderRow("#1024", "Walk-in Customer", "Rs. 850", "Completed", false));
        rows.add(createOrderRow("#1023", "Ram", "Rs. 450", "Preparing", false));
        rows.add(createOrderRow("#1022", "Sita", "Rs. 1,200", "Completed", false));
        rows.add(createOrderRow("#1021", "Hari", "Rs. 640", "Completed", false));
        rows.add(createOrderRow("#1020", "Gita", "Rs. 980", "Preparing", false));

        table.add(rows, BorderLayout.CENTER);

        panel.add(table, BorderLayout.CENTER);

        return panel;
    }


    // =========================================================
    // ORDER ROW
    // =========================================================

    private JPanel createOrderRow(
            String id,
            String customer,
            String amount,
            String status,
            boolean isHeading
    ) {

        JPanel row = new JPanel(new GridLayout(1, 4));
        row.setBackground(Color.WHITE);
        row.setBorder(BorderFactory.createMatteBorder(
                0, 0, 1, 0, new Color(240, 235, 230)));

        Font font = isHeading
                ? new Font("Segoe UI", Font.BOLD, 12)
                : new Font("Segoe UI", Font.PLAIN, 15);

        Font boldFont = isHeading
                ? font
                : new Font("Segoe UI", Font.BOLD, 15);

        JLabel idLabel = new JLabel(id);
        idLabel.setFont(boldFont);
        idLabel.setForeground(isHeading ? MUTED : TEXT);

        JLabel customerLabel = new JLabel(customer);
        customerLabel.setFont(font);
        customerLabel.setForeground(MUTED);

        JLabel amountLabel = new JLabel(amount);
        amountLabel.setFont(boldFont);
        amountLabel.setForeground(isHeading ? MUTED : TEXT);

        JLabel statusLabel = new JLabel(status);
        statusLabel.setFont(boldFont);

        if (isHeading) {
            statusLabel.setForeground(MUTED);
        } else if (status.equals("Completed")) {
            statusLabel.setForeground(GREEN);
        } else {
            statusLabel.setForeground(ORANGE);
        }

        row.add(idLabel);
        row.add(customerLabel);
        row.add(amountLabel);
        row.add(statusLabel);

        if (isHeading) {
            row.setPreferredSize(new Dimension(0, 32));
        }

        return row;
    }


    // =========================================================
    // BOTTOM MESSAGE
    // =========================================================

    private JPanel createBottomMessage() {

        Color bg = new Color(252, 249, 246);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(bg);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(232, 220, 210)),
                new EmptyBorder(18, 28, 18, 28)
        ));

        JPanel textPanel = new JPanel();
        textPanel.setBackground(bg);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        JLabel message = new JLabel("Keep your cafe running smoothly.");
        message.setFont(new Font("Segoe UI", Font.BOLD, 19));
        message.setForeground(DARK_BROWN);

        JLabel messageSub = new JLabel("Use the navigation menu to manage your cafe operations.");
        messageSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageSub.setForeground(MUTED);

        textPanel.add(message);
        textPanel.add(Box.createVerticalStrut(3));
        textPanel.add(messageSub);

        panel.add(textPanel, BorderLayout.CENTER);

        return panel;
    }


    // =========================================================
    // SHOW OTHER PANEL
    // =========================================================

    private void showPanel(JPanel panel) {

        content.removeAll();

        // setPreferredSize(content.getSize()) hataiyeko chha:
        // tyo le panel lai fixed size ma lock garthyo.
        // BorderLayout.CENTER le aafai pura space dinchha.
        content.setLayout(new BorderLayout());
        content.add(panel, BorderLayout.CENTER);

        content.revalidate();
        content.repaint();
    }


    // =========================================================
    // MAIN
    // =========================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new AdminDashboard());
    }
}