package com.example.mail.kafka;

import com.example.mail.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MailEventListener {

    private final EmailService emailService;

    @KafkaListener(topics = "user-events", groupId = "mail-group")
    public void listenUserRegistered(String message) {
        // Message format: USER_REGISTERED:<id>:<email>
        if (message.startsWith("USER_REGISTERED")) {
            String[] parts = message.split(":");
            String email = parts[2];

            String subject = "Welcome to Unbroke Bank!";
            String body = "Dear Customer,\n\nThank you for registering. We are excited to have you onboard!\n\nBest regards,\nUnbroke Bank Team";

            emailService.sendSimpleEmailAsync(email, subject, body);
        }
        else if (message.startsWith("PASSWORD_RESET")) {
            String[] parts = message.split(":");
            String email = parts[2];
            String code = parts[3];

            String subject = "Unbroke Bank Password Reset Request";
            String body = "Dear Customer,\n\nYour verification code is: " + code +
                    "\nThis code will expire in 10 minutes.\n\nRegards,\nUnbroke Bank Team";

            emailService.sendSimpleEmailAsync(email, subject, body);
        }
    }
}
