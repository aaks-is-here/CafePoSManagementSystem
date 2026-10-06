package ui;

import components.RoundedButton;
import components.RoundedPasswordField;
import components.RoundedTextField;
import components.RoundedComboBox;
import dao.LoginDAO;

import javax.swing.*;
import java.awt.*;

public class ForgotPassword extends JFrame {

    private RoundedTextField txtUsername;

    private RoundedPasswordField txtCurrentPassword;
    private RoundedPasswordField txtNewPassword;
    private RoundedPasswordField txtConfirmPassword;

    private JComboBox<String> cmbRole;

    private RoundedButton btnReset;
    private RoundedButton btnCancel;

    public ForgotPassword() {

        setTitle("Reset Password");
        setSize(520, 700);
        getContentPane().setBackground(new Color(250, 248, 245));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        initializeComponents();

        setVisible(true);
    }

    private void initializeComponents() {

        // =====================================================
        // TITLE
        // =====================================================

        JLabel title = new JLabel("Reset Password");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(new Color(45, 33, 25));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBounds(50, 25, 400, 40);


        // =====================================================
        // USERNAME
        // =====================================================

        JLabel lblUser = new JLabel("Username");
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblUser.setForeground(new Color(45, 33, 25));
        lblUser.setBounds(50, 80, 120, 20);

        txtUsername = new RoundedTextField(20);
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtUsername.setBounds(50, 105, 400, 42);


        // =====================================================
        // ROLE
        // =====================================================

        JLabel lblRole = new JLabel("Role");
        lblRole.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblRole.setForeground(new Color(45, 33, 25));
        lblRole.setBounds(50, 160, 120, 20);

        cmbRole = new RoundedComboBox<>();

        cmbRole.addItem("Admin");
        cmbRole.addItem("Cashier");

        cmbRole.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        cmbRole.setBackground(Color.WHITE);
        cmbRole.setBounds(50, 185, 400, 42);


        // =====================================================
        // CURRENT PASSWORD
        // =====================================================

        JLabel lblCurrent = new JLabel("Current Password");
        lblCurrent.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblCurrent.setForeground(new Color(45, 33, 25));
        lblCurrent.setBounds(50, 240, 180, 20);

        txtCurrentPassword = new RoundedPasswordField(20);
        txtCurrentPassword.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtCurrentPassword.setBounds(50, 265, 400, 42);


        // =====================================================
        // NEW PASSWORD
        // =====================================================

        JLabel lblNew = new JLabel("New Password");
        lblNew.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblNew.setForeground(new Color(45, 33, 25));
        lblNew.setBounds(50, 320, 150, 20);

        txtNewPassword = new RoundedPasswordField(20);
        txtNewPassword.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtNewPassword.setBounds(50, 345, 400, 42);


        // =====================================================
        // CONFIRM PASSWORD
        // =====================================================

        JLabel lblConfirm = new JLabel("Confirm Password");
        lblConfirm.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblConfirm.setForeground(new Color(45, 33, 25));
        lblConfirm.setBounds(50, 400, 180, 20);

        txtConfirmPassword = new RoundedPasswordField(20);
        txtConfirmPassword.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtConfirmPassword.setBounds(50, 425, 400, 42);


        // =====================================================
        // RESET BUTTON
        // =====================================================

        btnReset = new RoundedButton("RESET");
        btnReset.setBounds(50, 505, 180, 45);

        btnReset.addActionListener(e -> resetPassword());


        // =====================================================
        // CANCEL BUTTON
        // =====================================================

        btnCancel = new RoundedButton("CANCEL");
        btnCancel.setBounds(270, 505, 180, 45);

        btnCancel.addActionListener(e -> dispose());


        // =====================================================
        // ADD COMPONENTS
        // =====================================================

        add(title);

        add(lblUser);
        add(txtUsername);

        add(lblRole);
        add(cmbRole);

        add(lblCurrent);
        add(txtCurrentPassword);

        add(lblNew);
        add(txtNewPassword);

        add(lblConfirm);
        add(txtConfirmPassword);

        add(btnReset);
        add(btnCancel);
    }


    // =========================================================
    // RESET PASSWORD VALIDATION
    // =========================================================

    private void resetPassword() {

        String username = txtUsername.getText().trim();

        String currentPassword =
                new String(txtCurrentPassword.getPassword());

        String newPassword =
                new String(txtNewPassword.getPassword());

        String confirmPassword =
                new String(txtConfirmPassword.getPassword());

        String role =
                cmbRole.getSelectedItem().toString();


        // -----------------------------------------------------
        // USERNAME VALIDATION
        // -----------------------------------------------------

        if (username.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your username.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            txtUsername.requestFocus();
            return;
        }


        // -----------------------------------------------------
        // CURRENT PASSWORD VALIDATION
        // -----------------------------------------------------

        if (currentPassword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your current password.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            txtCurrentPassword.requestFocus();
            return;
        }


        // -----------------------------------------------------
        // NEW PASSWORD VALIDATION
        // -----------------------------------------------------

        if (newPassword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a new password.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            txtNewPassword.requestFocus();
            return;
        }


        // -----------------------------------------------------
        // PASSWORD LENGTH
        // -----------------------------------------------------

        if (newPassword.length() < 6) {

            JOptionPane.showMessageDialog(
                    this,
                    "New password must be at least 6 characters.",
                    "Weak Password",
                    JOptionPane.WARNING_MESSAGE
            );

            txtNewPassword.requestFocus();
            return;
        }


        // -----------------------------------------------------
        // CONFIRM PASSWORD VALIDATION
        // -----------------------------------------------------

        if (confirmPassword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please confirm your new password.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            txtConfirmPassword.requestFocus();
            return;
        }


        // -----------------------------------------------------
        // PASSWORD MATCH
        // -----------------------------------------------------

        if (!newPassword.equals(confirmPassword)) {

            JOptionPane.showMessageDialog(
                    this,
                    "New password and confirm password do not match.",
                    "Password Error",
                    JOptionPane.ERROR_MESSAGE
            );

            txtConfirmPassword.requestFocus();
            return;
        }


        // -----------------------------------------------------
        // OLD AND NEW PASSWORD CHECK
        // -----------------------------------------------------

        if (currentPassword.equals(newPassword)) {

            JOptionPane.showMessageDialog(
                    this,
                    "New password must be different from current password.",
                    "Password Error",
                    JOptionPane.WARNING_MESSAGE
            );

            txtNewPassword.requestFocus();
            return;
        }


        // -----------------------------------------------------
// RESET PASSWORD IN DATABASE
// -----------------------------------------------------

        LoginDAO loginDAO = new LoginDAO();

        boolean success = loginDAO.resetPassword(
                username,
                currentPassword,
                newPassword,
                role
        );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Password reset successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Current password is incorrect\n"
                            + "or username and role do not match.",
                    "Reset Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            txtCurrentPassword.requestFocus();
        }
    }
}