package ui;

import components.RoundedButton;
import components.RoundedComboBox;
import components.RoundedPasswordField;
import components.RoundedTextField;
import dao.LoginDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoginForm extends JFrame {

    JPanel leftPanel;
    JPanel rightPanel;

    RoundedTextField txtUsername;
    RoundedPasswordField txtPassword;

    RoundedComboBox<String> cmbRole;

    RoundedButton btnLogin;
    RoundedButton btnClear;

    JCheckBox chkShowPassword;

    JLabel lblForgot;
    JLabel lblRegister;

    private char defaultEcho;


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public LoginForm() {

        setTitle("Cafe POS Management System");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        /*
         * MAXIMIZE WINDOW
         * This will make the application fill the screen
         * while keeping the normal Windows title bar.
         */
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setResizable(true);

        /*
         * Main frame uses BorderLayout.
         */
        setLayout(new BorderLayout());

        createLeftPanel();
        createRightPanel();

        setVisible(true);
    }


    // =========================================================
    // LEFT PANEL
    // =========================================================

    private void createLeftPanel() {

        leftPanel = new JPanel();

        leftPanel.setBackground(
                new Color(45, 33, 25)
        );

        /*
         * BorderLayout makes the left panel responsive.
         */
        leftPanel.setLayout(
                new GridBagLayout()
        );


        // =====================================================
        // CENTER CONTENT
        // =====================================================

        JPanel centerPanel = new JPanel();

        centerPanel.setOpaque(false);

        centerPanel.setLayout(
                new BoxLayout(
                        centerPanel,
                        BoxLayout.Y_AXIS
                )
        );


        // =====================================================
        // TITLE
        // =====================================================

        JLabel title = new JLabel(
                "JAVA'S JAVA"
        );

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        title.setForeground(
                Color.WHITE
        );

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        34
                )
        );


        // =====================================================
        // SUBTITLE
        // =====================================================

        JLabel sub = new JLabel(
                "Cafe POS Management"
        );

        sub.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        sub.setForeground(
                Color.LIGHT_GRAY
        );

        sub.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );


        // =====================================================
        // VERSION
        // =====================================================

        JLabel version = new JLabel(
                "Version 1.0"
        );

        version.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        version.setForeground(
                Color.GRAY
        );

        version.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );


        // =====================================================
        // ADD LEFT CONTENT
        // =====================================================

        centerPanel.add(title);

        centerPanel.add(
                Box.createVerticalStrut(18)
        );

        centerPanel.add(sub);

        centerPanel.add(
                Box.createVerticalStrut(40)
        );

        centerPanel.add(version);


        // =====================================================
        // ADD CENTER PANEL
        // =====================================================

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;

        gbc.anchor = GridBagConstraints.CENTER;

        leftPanel.add(
                centerPanel,
                gbc
        );


        // =====================================================
        // RESPONSIVE WIDTH
        // =====================================================

        /*
         * Left side takes approximately 35% of screen.
         */
        leftPanel.setPreferredSize(
                new Dimension(
                        500,
                        700
                )
        );

        add(
                leftPanel,
                BorderLayout.WEST
        );
    }


    // =========================================================
    // RIGHT PANEL
    // =========================================================

    private void createRightPanel() {

        rightPanel = new JPanel();

        rightPanel.setBackground(
                Color.WHITE
        );

        rightPanel.setLayout(
                new GridBagLayout()
        );


        // =====================================================
        // MAIN FORM PANEL
        // =====================================================

        JPanel formPanel = new JPanel();

        formPanel.setBackground(
                Color.WHITE
        );

        formPanel.setLayout(
                new GridBagLayout()
        );


        // =====================================================
        // GRID BAG SETTINGS
        // =====================================================

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.anchor =
                GridBagConstraints.WEST;

        gbc.insets =
                new Insets(
                        5,
                        0,
                        5,
                        0
                );


        // =====================================================
        // WELCOME
        // =====================================================

        JLabel welcome =
                new JLabel(
                        "Welcome Back!"
                );

        welcome.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        32
                )
        );

        welcome.setForeground(
                new Color(35, 35, 35)
        );


        gbc.gridx = 0;
        gbc.gridy = 0;

        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        35,
                        0
                );

        formPanel.add(
                welcome,
                gbc
        );


        // =====================================================
        // USERNAME LABEL
        // =====================================================

        JLabel user =
                new JLabel(
                        "Username"
                );

        user.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );


        gbc.gridx = 0;
        gbc.gridy = 1;

        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        7,
                        0
                );

        formPanel.add(
                user,
                gbc
        );


        // =====================================================
        // USERNAME FIELD
        // =====================================================

        txtUsername =
                new RoundedTextField(20);

        txtUsername.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        txtUsername.setPreferredSize(
                new Dimension(
                        430,
                        45
                )
        );


        gbc.gridx = 0;
        gbc.gridy = 2;

        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        22,
                        0
                );

        formPanel.add(
                txtUsername,
                gbc
        );


        // =====================================================
        // PASSWORD LABEL
        // =====================================================

        JLabel pass =
                new JLabel(
                        "Password"
                );

        pass.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );


        gbc.gridx = 0;
        gbc.gridy = 3;

        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        7,
                        0
                );

        formPanel.add(
                pass,
                gbc
        );


        // =====================================================
        // PASSWORD FIELD
        // =====================================================

        txtPassword =
                new RoundedPasswordField(20);

        txtPassword.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        txtPassword.setPreferredSize(
                new Dimension(
                        430,
                        45
                )
        );

        defaultEcho =
                txtPassword.getEchoChar();


        gbc.gridx = 0;
        gbc.gridy = 4;

        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        8,
                        0
                );

        formPanel.add(
                txtPassword,
                gbc
        );


        // =====================================================
        // SHOW PASSWORD
        // =====================================================

        chkShowPassword =
                new JCheckBox(
                        "Show Password"
                );

        chkShowPassword.setBackground(
                Color.WHITE
        );

        chkShowPassword.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );


        chkShowPassword.addActionListener(
                e -> {

                    if (
                            chkShowPassword.isSelected()
                    ) {

                        txtPassword.setEchoChar(
                                (char) 0
                        );

                    } else {

                        txtPassword.setEchoChar(
                                defaultEcho
                        );
                    }
                }
        );


        gbc.gridx = 0;
        gbc.gridy = 5;

        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        22,
                        0
                );

        formPanel.add(
                chkShowPassword,
                gbc
        );


        // =====================================================
        // ROLE LABEL
        // =====================================================

        JLabel role =
                new JLabel(
                        "Login As"
                );

        role.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );


        gbc.gridx = 0;
        gbc.gridy = 6;

        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        7,
                        0
                );

        formPanel.add(
                role,
                gbc
        );


        // =====================================================
        // ROLE COMBO BOX
        // =====================================================

        cmbRole =
                new RoundedComboBox<>();

        cmbRole.addItem("Admin");
        cmbRole.addItem("Cashier");

        cmbRole.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        cmbRole.setBackground(
                Color.WHITE
        );

        cmbRole.setPreferredSize(
                new Dimension(
                        430,
                        45
                )
        );


        gbc.gridx = 0;
        gbc.gridy = 7;

        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        30,
                        0
                );

        formPanel.add(
                cmbRole,
                gbc
        );


        // =====================================================
        // LOGIN BUTTON
        // =====================================================

        btnLogin =
                new RoundedButton(
                        "LOGIN"
                );

        btnLogin.setPreferredSize(
                new Dimension(
                        205,
                        50
                )
        );

        btnLogin.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        15
                )
        );

        btnLogin.addActionListener(
                e -> login()
        );


        // =====================================================
        // CLEAR BUTTON
        // =====================================================

        btnClear =
                new RoundedButton(
                        "CLEAR"
                );

        btnClear.setPreferredSize(
                new Dimension(
                        205,
                        50
                )
        );

        btnClear.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        15
                )
        );


        btnClear.addActionListener(
                e -> {

                    txtUsername.setText("");

                    txtPassword.setText("");

                    cmbRole.setSelectedIndex(0);

                    chkShowPassword.setSelected(false);

                    txtPassword.setEchoChar(
                            defaultEcho
                    );

                    txtUsername.requestFocus();
                }
        );


        // =====================================================
        // BUTTON PANEL
        // =====================================================

        JPanel buttonPanel =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                20,
                                0
                        )
                );

        buttonPanel.setBackground(
                Color.WHITE
        );

        buttonPanel.add(
                btnLogin
        );

        buttonPanel.add(
                btnClear
        );


        gbc.gridx = 0;
        gbc.gridy = 8;

        gbc.gridwidth = 2;

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        25,
                        0
                );

        formPanel.add(
                buttonPanel,
                gbc
        );


        // =====================================================
        // BOTTOM LINKS
        // =====================================================

        JPanel linksPanel =
                new JPanel(
                        new GridLayout(
                                1,
                                2
                        )
                );

        linksPanel.setBackground(
                Color.WHITE
        );

        linksPanel.setPreferredSize(
                new Dimension(
                        430,
                        30
                )
        );


        // =====================================================
        // FORGOT PASSWORD
        // =====================================================

        lblForgot =
                new JLabel(
                        "<HTML><U>Reset Password?</U></HTML>"
                );

        lblForgot.setForeground(
                new Color(
                        205,
                        133,
                        63
                )
        );

        lblForgot.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        lblForgot.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );


        lblForgot.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            MouseEvent e
                    ) {

                        new ForgotPassword();
                    }
                }
        );


        // =====================================================
        // REGISTER
        // =====================================================

        lblRegister =
                new JLabel(
                        "<HTML><U>Register</U></HTML>"
                );

        lblRegister.setHorizontalAlignment(
                SwingConstants.RIGHT
        );

        lblRegister.setForeground(
                new Color(
                        205,
                        133,
                        63
                )
        );

        lblRegister.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        lblRegister.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );


        lblRegister.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            MouseEvent e
                    ) {

                        // Close login
                        dispose();

                        // Open register
                        new RegisterForm();
                    }
                }
        );


        linksPanel.add(
                lblForgot
        );

        linksPanel.add(
                lblRegister
        );


        gbc.gridx = 0;
        gbc.gridy = 9;

        gbc.gridwidth = 2;

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        0
                );

        formPanel.add(
                linksPanel,
                gbc
        );


        // =====================================================
        // ADD FORM TO RIGHT PANEL
        // =====================================================

        GridBagConstraints rightGbc =
                new GridBagConstraints();

        rightGbc.gridx = 0;
        rightGbc.gridy = 0;

        rightGbc.anchor =
                GridBagConstraints.CENTER;

        rightGbc.weightx = 1.0;
        rightGbc.weighty = 1.0;

        rightPanel.add(
                formPanel,
                rightGbc
        );


        // =====================================================
        // ADD RIGHT PANEL
        // =====================================================

        add(
                rightPanel,
                BorderLayout.CENTER
        );
    }


    // =========================================================
    // LOGIN
    // =========================================================

    private void login() {

        String username =
                txtUsername.getText().trim();

        String password =
                String.valueOf(
                        txtPassword.getPassword()
                );

        String role =
                cmbRole
                        .getSelectedItem()
                        .toString();


        // =====================================================
        // VALIDATION
        // =====================================================

        if (
                username.isEmpty()
                        ||
                        password.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Login",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // =====================================================
        // LOGIN DAO
        // =====================================================

        LoginDAO dao =
                new LoginDAO();

        boolean success =
                dao.validateLogin(
                        username,
                        password,
                        role
                );


        // =====================================================
        // LOGIN SUCCESS
        // =====================================================

        if (success) {

            JDialog loading =
                    new JDialog(
                            this,
                            "Loading",
                            true
                    );

            loading.setSize(
                    250,
                    100
            );

            loading.setLocationRelativeTo(
                    this
            );

            loading.setUndecorated(
                    true
            );


            // =================================================
            // LOADING PANEL
            // =================================================

            JPanel panel =
                    new JPanel(
                            new BorderLayout()
                    );

            panel.setBorder(
                    BorderFactory.createLineBorder(
                            new Color(
                                    205,
                                    133,
                                    63
                            ),
                            2
                    )
            );

            panel.setBackground(
                    Color.WHITE
            );


            // =================================================
            // LOADING LABEL
            // =================================================

            JLabel lbl =
                    new JLabel(
                            "Logging in...",
                            SwingConstants.CENTER
                    );

            lbl.setFont(
                    new Font(
                            "Segoe UI",
                            Font.BOLD,
                            16
                    )
            );


            // =================================================
            // PROGRESS BAR
            // =================================================

            JProgressBar progress =
                    new JProgressBar();

            progress.setIndeterminate(
                    true
            );


            panel.add(
                    lbl,
                    BorderLayout.CENTER
            );

            panel.add(
                    progress,
                    BorderLayout.SOUTH
            );

            loading.add(
                    panel
            );


            // =================================================
            // LOGIN THREAD
            // =================================================

            new Thread(
                    () -> {

                        try {

                            Thread.sleep(
                                    1200
                            );

                        } catch (
                                Exception ignored
                        ) {
                        }


                        loading.dispose();


                        SwingUtilities.invokeLater(
                                () -> {

                                    // Close login
                                    dispose();


                                    // =================================
                                    // ADMIN
                                    // =================================

                                    if (
                                            role.equals(
                                                    "Admin"
                                            )
                                    ) {

                                        new AdminDashboard()
                                                .setVisible(
                                                        true
                                                );
                                    }


                                    // =================================
                                    // CASHIER
                                    // =================================

                                    else if (
                                            role.equals(
                                                    "Cashier"
                                            )
                                    ) {

                                        new CashierDashboard()
                                                .setVisible(
                                                        true
                                                );
                                    }

                                }
                        );

                    }
            ).start();


            loading.setVisible(
                    true
            );

        }


        // =====================================================
        // LOGIN FAILED
        // =====================================================

        else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =========================================================
    // MAIN
    // =========================================================

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(
                () -> {

                    new LoginForm();

                }
        );
    }
}