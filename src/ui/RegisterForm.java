package ui;

import components.RoundedButton;
import components.RoundedPasswordField;
import components.RoundedTextField;
import components.RoundedComboBox;
import dao.RegisterDAO;
import service.EmailService;

import javax.swing.*;
import java.awt.*;

public class RegisterForm extends JFrame {

    private RoundedTextField txtFullName;
    private RoundedTextField txtUsername;
    private RoundedTextField txtEmail;

    private RoundedPasswordField txtPassword;
    private RoundedPasswordField txtConfirmPassword;

    private JComboBox<String> cmbRole;

    private RoundedButton btnRegister;
    private RoundedButton btnCancel;

    private RegisterDAO registerDAO;


    public RegisterForm() {

        registerDAO = new RegisterDAO();

        setTitle("JAVA'S JAVA - Register");
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        initializeComponents();

        setVisible(true);
    }


    // =========================================================
    // INITIALIZE COMPONENTS
    // =========================================================

    private void initializeComponents() {

        // =====================================================
        // LEFT PANEL
        // =====================================================

        JPanel leftPanel = new JPanel(null);

        leftPanel.setBackground(
                new Color(45, 33, 25)
        );

        leftPanel.setBounds(
                0, 0, 360, 650
        );

        add(leftPanel);


        // =====================================================
        // LOGO
        // =====================================================

        JLabel logo = new JLabel("JAVA'S JAVA");

        logo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        30
                )
        );

        logo.setForeground(Color.WHITE);

        logo.setBounds(
                55, 190, 280, 45
        );

        leftPanel.add(logo);


        // =====================================================
        // SUBTITLE
        // =====================================================

        JLabel subtitle =
                new JLabel("Cafe POS Management");

        subtitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        subtitle.setForeground(
                new Color(210, 210, 210)
        );

        subtitle.setBounds(
                57, 240, 250, 30
        );

        leftPanel.add(subtitle);


        // =====================================================
        // VERSION
        // =====================================================

        JLabel version =
                new JLabel("Version 1.0");

        version.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        version.setForeground(
                new Color(160, 160, 160)
        );

        version.setBounds(
                140, 590, 100, 25
        );

        leftPanel.add(version);


        // =====================================================
        // RIGHT PANEL
        // =====================================================

        JPanel rightPanel = new JPanel(null);

        rightPanel.setBackground(Color.WHITE);

        rightPanel.setBounds(
                360, 0, 540, 650
        );

        add(rightPanel);


        // =====================================================
        // TITLE
        // =====================================================

        JLabel title =
                new JLabel("Create Account");

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        title.setForeground(
                new Color(45, 33, 25)
        );

        title.setBounds(
                55, 35, 400, 40
        );

        rightPanel.add(title);


        // =====================================================
        // FULL NAME
        // =====================================================

        JLabel lblFullName =
                new JLabel("Full Name");

        lblFullName.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        lblFullName.setForeground(
                new Color(45, 33, 25)
        );

        lblFullName.setBounds(
                55, 90, 150, 20
        );

        rightPanel.add(lblFullName);


        txtFullName =
                new RoundedTextField(20);

        txtFullName.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        txtFullName.setBounds(
                55, 115, 430, 40
        );

        rightPanel.add(txtFullName);


        // =====================================================
        // USERNAME
        // =====================================================

        JLabel lblUsername =
                new JLabel("Username");

        lblUsername.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        lblUsername.setForeground(
                new Color(45, 33, 25)
        );

        lblUsername.setBounds(
                55, 165, 150, 20
        );

        rightPanel.add(lblUsername);


        txtUsername =
                new RoundedTextField(20);

        txtUsername.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        txtUsername.setBounds(
                55, 190, 205, 40
        );

        rightPanel.add(txtUsername);


        // =====================================================
        // EMAIL
        // =====================================================

        JLabel lblEmail =
                new JLabel("Email Address");

        lblEmail.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        lblEmail.setForeground(
                new Color(45, 33, 25)
        );

        lblEmail.setBounds(
                280, 165, 150, 20
        );

        rightPanel.add(lblEmail);


        txtEmail =
                new RoundedTextField(20);

        txtEmail.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        txtEmail.setBounds(
                280, 190, 205, 40
        );

        rightPanel.add(txtEmail);


        // =====================================================
        // PASSWORD
        // =====================================================

        JLabel lblPassword =
                new JLabel("Password");

        lblPassword.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        lblPassword.setForeground(
                new Color(45, 33, 25)
        );

        lblPassword.setBounds(
                55, 240, 150, 20
        );

        rightPanel.add(lblPassword);


        txtPassword =
                new RoundedPasswordField(20);

        txtPassword.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        txtPassword.setBounds(
                55, 265, 205, 40
        );

        rightPanel.add(txtPassword);


        // =====================================================
        // CONFIRM PASSWORD
        // =====================================================

        JLabel lblConfirm =
                new JLabel("Confirm Password");

        lblConfirm.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        lblConfirm.setForeground(
                new Color(45, 33, 25)
        );

        lblConfirm.setBounds(
                280, 240, 150, 20
        );

        rightPanel.add(lblConfirm);


        txtConfirmPassword =
                new RoundedPasswordField(20);

        txtConfirmPassword.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        txtConfirmPassword.setBounds(
                280, 265, 205, 40
        );

        rightPanel.add(txtConfirmPassword);


        // =====================================================
        // ROLE
        // =====================================================

        JLabel lblRole =
                new JLabel("Role");

        lblRole.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        lblRole.setForeground(
                new Color(45, 33, 25)
        );

        lblRole.setBounds(
                55, 315, 100, 20
        );

        rightPanel.add(lblRole);


        cmbRole =
                new RoundedComboBox<>();

        // Registration bata Cashier matra create garna dine
        cmbRole.addItem("Cashier");

        cmbRole.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        cmbRole.setBackground(Color.WHITE);

        cmbRole.setBounds(
                55, 340, 430, 40
        );

        rightPanel.add(cmbRole);


        // =====================================================
        // REGISTER BUTTON
        // =====================================================

        btnRegister =
                new RoundedButton("REGISTER");

        btnRegister.setBounds(
                55, 410, 205, 45
        );

        rightPanel.add(btnRegister);


        btnRegister.addActionListener(
                e -> registerUser()
        );


        // =====================================================
        // CANCEL BUTTON
        // =====================================================

        btnCancel =
                new RoundedButton("CANCEL");

        btnCancel.setBounds(
                280, 410, 205, 45
        );

        rightPanel.add(btnCancel);


        btnCancel.addActionListener(
                e -> dispose()
        );


        // =====================================================
        // LOGIN LINK
        // =====================================================

        JLabel loginText =
                new JLabel(
                        "Already have an account? Login"
                );

        loginText.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        loginText.setForeground(
                new Color(205, 133, 63)
        );

        loginText.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        loginText.setBounds(
                145, 485, 250, 25
        );

        rightPanel.add(loginText);


        loginText.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            java.awt.event.MouseEvent e) {

                        dispose();

                        new LoginForm();
                    }
                }
        );
    }


    // =========================================================
    // REGISTER USER
    // =========================================================

    private void registerUser() {

        String fullName =
                txtFullName.getText().trim();

        String username =
                txtUsername.getText().trim();

        String email =
                txtEmail.getText().trim();

        String password =
                new String(
                        txtPassword.getPassword()
                );

        String confirmPassword =
                new String(
                        txtConfirmPassword.getPassword()
                );

        String role =
                cmbRole.getSelectedItem().toString();


        // =====================================================
        // FULL NAME
        // =====================================================

        if (fullName.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your full name.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            txtFullName.requestFocus();
            return;
        }


        // =====================================================
        // USERNAME
        // =====================================================

        if (username.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a username.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            txtUsername.requestFocus();
            return;
        }


        if (username.length() < 3) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username must be at least 3 characters.",
                    "Invalid Username",
                    JOptionPane.WARNING_MESSAGE
            );

            txtUsername.requestFocus();
            return;
        }


        // =====================================================
        // EMAIL
        // =====================================================

        if (email.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your email address.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            txtEmail.requestFocus();
            return;
        }


        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
        )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address.",
                    "Invalid Email",
                    JOptionPane.WARNING_MESSAGE
            );

            txtEmail.requestFocus();
            return;
        }


        // =====================================================
        // PASSWORD
        // =====================================================

        if (password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a password.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            txtPassword.requestFocus();
            return;
        }


        if (password.length() < 6) {

            JOptionPane.showMessageDialog(
                    this,
                    "Password must be at least 6 characters.",
                    "Weak Password",
                    JOptionPane.WARNING_MESSAGE
            );

            txtPassword.requestFocus();
            return;
        }


        // =====================================================
        // CONFIRM PASSWORD
        // =====================================================

        if (confirmPassword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please confirm your password.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            txtConfirmPassword.requestFocus();
            return;
        }


        if (!password.equals(confirmPassword)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Password and confirm password do not match.",
                    "Password Error",
                    JOptionPane.ERROR_MESSAGE
            );

            txtConfirmPassword.requestFocus();
            return;
        }


        // =====================================================
        // CHECK USERNAME
        // =====================================================

        if (registerDAO.usernameExists(username)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username already exists.\n"
                            + "Please choose another username.",
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            txtUsername.requestFocus();
            return;
        }

        // =====================================================
// CHECK EMAIL
// =====================================================

        if (registerDAO.emailExists(email)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Email already exists.\n"
                            + "Please use another email.",
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            txtEmail.requestFocus();
            return;
        }


        // =====================================================
        // REGISTER USER
        // =====================================================

        boolean success =
                registerDAO.registerUser(
                        fullName,
                        username,
                        email,
                        password,
                        role
                );


        // =====================================================
        // SUCCESS
        // =====================================================

        if (success) {

            // =====================================================
            // SEND REGISTRATION EMAIL
            // =====================================================

            String subject = "JAVA'S JAVA - Registration Successful";

            String message =
                    "Hello " + fullName + ",\n\n"
                            + "Welcome to JAVA'S JAVA Cafe POS!\n\n"
                            + "Your account has been successfully created.\n\n"
                            + "Username: " + username + "\n"
                            + "Role: " + role + "\n\n"
                            + "You can now login to the JAVA'S JAVA Cafe POS system.\n\n"
                            + "Thank you,\n"
                            + "JAVA'S JAVA Cafe POS";

            boolean emailSent =
                    EmailService.sendEmail(
                            email,
                            subject,
                            message
                    );


            // =====================================================
            // SUCCESS MESSAGE
            // =====================================================

            if (emailSent) {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration successful!\n\n"
                                + "Username: " + username
                                + "\nRole: " + role
                                + "\n\n"
                                + "A confirmation email has been sent to:\n"
                                + email,
                        "Registration Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration successful!\n\n"
                                + "Username: " + username
                                + "\nRole: " + role
                                + "\n\n"
                                + "However, the confirmation email could not be sent.",
                        "Registration Successful",
                        JOptionPane.WARNING_MESSAGE
                );
            }


            dispose();

            new LoginForm();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Registration failed.\n"
                            + "Please try again.",
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =========================================================
    // MAIN
    // =========================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new RegisterForm()
        );
    }
}