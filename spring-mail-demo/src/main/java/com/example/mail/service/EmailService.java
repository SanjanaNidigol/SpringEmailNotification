
// src/main/java/com/example/mail/service/EmailService.java
package com.example.mail.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value; // Import for @Value annotation
import org.springframework.core.io.FileSystemResource; // For attachments
import org.springframework.mail.MailException; // Spring's mail exception
import org.springframework.mail.SimpleMailMessage; // For simple text emails
import org.springframework.mail.javamail.JavaMailSender; // Core Spring Mail interface
import org.springframework.mail.javamail.MimeMessageHelper; // For complex emails (HTML, attachments)
import org.springframework.scheduling.annotation.Async; // For asynchronous sending
import org.springframework.stereotype.Service;

import java.io.File;
@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}") // Inject the sender's email from properties
    private String senderEmail;

    // Spring automatically injects JavaMailSender configured from application.properties
    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    /**
     * Sends a simple text email.
     * @param to The recipient's email address.
     * @param subject The subject of the email.
     * @param text The plain text content of the email.
     */
    public void sendSimpleEmail(String to, String subject, String text) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(senderEmail); // Use the injected senderEmail
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            mailSender.send(message);
            System.out.println("Simple email sent successfully to " + to);
        } catch (MailException e) {
            System.err.println("Failed to send simple email to " + to + ": " + e.getMessage());
            // In a real application, you might log the error, retry, or notify an admin.
        }
    }

    /**
     * Sends a rich HTML email with optional attachment.
     * @param to The recipient's email address.
     * @param subject The subject of the email.
     * @param htmlContent The HTML content of the email.
     * @param attachmentPath Optional path to a file to attach.
     */
    public void sendComplexEmail(String to, String subject, String htmlContent, String attachmentPath) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            // true for multipart message (e.g., HTML + attachment)
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setFrom(senderEmail); // Use the injected senderEmail
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true); // true indicates HTML content

            if (attachmentPath != null && !attachmentPath.isEmpty()) {
                File attachment = new File(attachmentPath);
                if (attachment.exists()) {
                    FileSystemResource file = new FileSystemResource(attachment);
                    helper.addAttachment(file.getFilename(), file);
                    System.out.println("Attached file: " + file.getFilename());
                } else {
                    System.err.println("Attachment file not found: " + attachmentPath);
                }
            }

            mailSender.send(message);
            System.out.println("Complex email sent successfully to " + to);
        } catch (MessagingException | MailException e) {
            System.err.println("Failed to send complex email to " + to + ": " + e.getMessage());
            e.printStackTrace(); // Print stack trace for more details on MessagingException
        }
    }

    /**
     * Sends a simple text email asynchronously.
     * The method will return immediately, and email sending will happen in a separate thread.
     * @param to The recipient's email address.
     * @param subject The subject of the email.
     * @param text The plain text content of the email.
     */
    @Async // Marks this method to be executed in a separate thread
    public void sendSimpleEmailAsync(String to, String subject, String text) {
        System.out.println("Attempting to send simple email asynchronously to " + to + " from thread: " + Thread.currentThread().getName());
        sendSimpleEmail(to, subject, text); // Re-use the synchronous sending logic
    }

    /**
     * Sends a rich HTML email with optional attachment asynchronously.
     * @param to The recipient's email address.
     * @param subject The subject of the email.
     * @param htmlContent The HTML content of the email.
     * @param attachmentPath Optional path to a file to attach.
     */
    @Async
    public void sendComplexEmailAsync(String to, String subject, String htmlContent, String attachmentPath) {
        System.out.println("Attempting to send complex email asynchronously to " + to + " from thread: " + Thread.currentThread().getName());
        sendComplexEmail(to, subject, htmlContent, attachmentPath); // Re-use the synchronous sending logic
    }
}