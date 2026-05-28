package com.example.mail.service;

import com.example.mail.client.UserClient;
import com.example.mail.dto.UserDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class MailConsumerService {

    private final EmailServiceNew mailSenderService;
    private final UserClient userClient;
    private final ObjectMapper objectMapper;

    public MailConsumerService(EmailServiceNew mailSenderService, UserClient userClient, ObjectMapper objectMapper) {
        this.mailSenderService = mailSenderService;
        this.userClient = userClient;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "account-events", groupId = "notification-service")
    public void consumeAccountEvent(String message) {
        try {
            Map<String, Object> event = objectMapper.readValue(message, Map.class);

            if ("ACCOUNT_CREATED".equals(event.get("eventType"))) {
                Long userId = Long.valueOf(event.get("userId").toString());
                String accountNumber = event.get("accountNumber").toString();
                String accountType = event.get("accountType").toString();

                UserDto user = userClient.getUserById(userId);

                String subject = "Your new bank account is created";
                String body = "Dear " + user.getFirstName() + " " + user.getLastName() + ",\n\n" +
                        "Your account has been created successfully.\n" +
                        "Account Number: " + accountNumber + "\n" +
                        "Account Type: " + accountType + "\n\n" +
                        "Thank you for banking with us!"+
                        "Unbroke Bank Team";

                mailSenderService.sendEmail(user.getEmail(), subject, body);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

