package ui;

import components.RoundedButton;

import javax.swing.*;
import java.awt.*;

public class PaymentDialog extends JDialog {

    private double totalAmount;

    private JTextField txtCashReceived;
    private JComboBox<String> cmbPaymentMethod;

    private JLabel lblTotal;
    private JLabel lblChange;

    private boolean paymentConfirmed = false;

    public PaymentDialog(JFrame parent, double totalAmount) {

        super(parent, "Payment", true);

        this.totalAmount = totalAmount;

        setSize(430, 420);
        setLocationRelativeTo(parent);
        setResizable(false);

        createUI();
    }

    private void createUI() {

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(Color.WHITE);
        setContentPane(mainPanel);

        // ================= TITLE =================

        JLabel title = new JLabel("Payment");
        title.setFont(
                new Font("Segoe UI", Font.BOLD, 25)
        );
        title.setForeground(
                new Color(45, 33, 25)
        );
        title.setBounds(30, 25, 300, 35);

        mainPanel.add(title);


        // ================= TOTAL =================

        JLabel totalText = new JLabel("Total Amount");
        totalText.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );
        totalText.setBounds(30, 80, 150, 25);

        mainPanel.add(totalText);

        lblTotal = new JLabel(
                String.format(
                        "Rs. %.2f",
                        totalAmount
                )
        );

        lblTotal.setFont(
                new Font("Segoe UI", Font.BOLD, 22)
        );

        lblTotal.setForeground(
                new Color(205, 133, 63)
        );

        lblTotal.setBounds(250, 75, 130, 35);
        lblTotal.setHorizontalAlignment(
                SwingConstants.RIGHT
        );

        mainPanel.add(lblTotal);


        // ================= PAYMENT METHOD =================

        JLabel methodText =
                new JLabel("Payment Method");

        methodText.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        methodText.setBounds(
                30, 130, 150, 25
        );

        mainPanel.add(methodText);

        cmbPaymentMethod =
                new JComboBox<>(
                        new String[]{
                                "Cash",
                                "Card",
                                "QR"
                        }
                );

        cmbPaymentMethod.setBounds(
                190, 125, 190, 35
        );

        cmbPaymentMethod.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        mainPanel.add(cmbPaymentMethod);


        // ================= CASH RECEIVED =================

        JLabel cashText =
                new JLabel("Cash Received");

        cashText.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        cashText.setBounds(
                30, 185, 150, 25
        );

        mainPanel.add(cashText);

        txtCashReceived =
                new JTextField();

        txtCashReceived.setBounds(
                190, 180, 190, 35
        );

        txtCashReceived.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        txtCashReceived.setHorizontalAlignment(
                SwingConstants.RIGHT
        );

        mainPanel.add(txtCashReceived);


        // ================= CHANGE =================

        JLabel changeText =
                new JLabel("Change");

        changeText.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
        );

        changeText.setBounds(
                30, 240, 150, 25
        );

        mainPanel.add(changeText);

        lblChange =
                new JLabel("Rs. 0.00");

        lblChange.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        lblChange.setForeground(
                new Color(45, 33, 25)
        );

        lblChange.setBounds(
                190, 235, 190, 30
        );

        lblChange.setHorizontalAlignment(
                SwingConstants.RIGHT
        );

        mainPanel.add(lblChange);


        // ================= CALCULATE CHANGE =================

        txtCashReceived
                .getDocument()
                .addDocumentListener(
                        new javax.swing.event.DocumentListener() {

                            public void insertUpdate(
                                    javax.swing.event.DocumentEvent e) {
                                calculateChange();
                            }

                            public void removeUpdate(
                                    javax.swing.event.DocumentEvent e) {
                                calculateChange();
                            }

                            public void changedUpdate(
                                    javax.swing.event.DocumentEvent e) {
                                calculateChange();
                            }
                        }
                );


        // ================= METHOD CHANGE =================

        cmbPaymentMethod.addActionListener(
                e -> {

                    String method =
                            cmbPaymentMethod
                                    .getSelectedItem()
                                    .toString();

                    if (!method.equals("Cash")) {

                        txtCashReceived.setText(
                                String.format(
                                        "%.2f",
                                        totalAmount
                                )
                        );

                        txtCashReceived.setEnabled(false);

                        lblChange.setText(
                                "Rs. 0.00"
                        );

                    } else {

                        txtCashReceived.setEnabled(true);
                        txtCashReceived.setText("");
                        lblChange.setText(
                                "Rs. 0.00"
                        );
                    }
                }
        );


        // ================= BUTTONS =================

        RoundedButton cancelButton =
                new RoundedButton("CANCEL");

        cancelButton.setBounds(
                30, 315, 150, 40
        );

        mainPanel.add(cancelButton);


        RoundedButton confirmButton =
                new RoundedButton("CONFIRM PAYMENT");

        confirmButton.setBounds(
                200, 315, 180, 40
        );

        mainPanel.add(confirmButton);


        cancelButton.addActionListener(
                e -> dispose()
        );

        confirmButton.addActionListener(
                e -> confirmPayment()
        );
    }


    // =========================================================
    // CALCULATE CHANGE
    // =========================================================

    private void calculateChange() {

        if (!txtCashReceived.isEnabled()) {
            return;
        }

        try {

            double cash =
                    Double.parseDouble(
                            txtCashReceived
                                    .getText()
                                    .trim()
                    );

            double change =
                    cash - totalAmount;

            if (change >= 0) {

                lblChange.setText(
                        String.format(
                                "Rs. %.2f",
                                change
                        )
                );

            } else {

                lblChange.setText(
                        "Insufficient"
                );
            }

        } catch (Exception e) {

            lblChange.setText(
                    "Rs. 0.00"
            );
        }
    }


    // =========================================================
    // CONFIRM PAYMENT
    // =========================================================

    private void confirmPayment() {

        String method =
                cmbPaymentMethod
                        .getSelectedItem()
                        .toString();


        // CASH PAYMENT

        if (method.equals("Cash")) {

            String cashText =
                    txtCashReceived
                            .getText()
                            .trim();

            if (cashText.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter cash received.",
                        "Payment",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            try {

                double cash =
                        Double.parseDouble(cashText);

                if (cash < totalAmount) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Insufficient cash received.",
                            "Payment",
                            JOptionPane.WARNING_MESSAGE
                    );

                    return;
                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid amount.",
                        "Payment",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }
        }


        paymentConfirmed = true;

        JOptionPane.showMessageDialog(
                this,
                "Payment successful!",
                "Payment",
                JOptionPane.INFORMATION_MESSAGE
        );

        dispose();
    }


    // =========================================================
    // GET PAYMENT STATUS
    // =========================================================

    public boolean isPaymentConfirmed() {
        return paymentConfirmed;
    }
}