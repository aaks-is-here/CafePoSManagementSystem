package service;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class EmailService {

    // Timro Gmail address
    private static final String SENDER_EMAIL = "sthaaks1@gmail.com";

    // Google bata banayeko 16-character App Password
    private static final String APP_PASSWORD = "czdp frpr ailq pmoj";


    public static boolean sendEmail(
            String receiverEmail,
            String subject,
            String messageText
    ) {

        Properties properties = new Properties();

        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");


        Session session = Session.getInstance(
                properties,
                new Authenticator() {

                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {

                        return new PasswordAuthentication(
                                SENDER_EMAIL,
                                APP_PASSWORD
                        );
                    }
                }
        );


        try {

            Message message = new MimeMessage(session);

            message.setFrom(
                    new InternetAddress(SENDER_EMAIL)
            );

            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(receiverEmail)
            );

            message.setSubject(subject);

            message.setText(messageText);

            Transport.send(message);

            System.out.println("Email sent successfully!");

            return true;

        } catch (MessagingException e) {

            e.printStackTrace();

            return false;
        }
    }

    public static void main(String[] args) {

        boolean result = sendEmail(
                "TEST_RECEIVER@gmail.com",
                "JAVA'S JAVA - Test Email",
                "Hello! This is a test email from JAVA'S JAVA Cafe POS."
        );

        if (result) {
            System.out.println("TEST EMAIL SENT!");
        } else {
            System.out.println("EMAIL FAILED!");
        }
    }
}