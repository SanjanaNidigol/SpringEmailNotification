package com.example.mail.service;

import com.example.mail.client.AccountClient;
import com.example.mail.client.UserClient;
import com.example.mail.dto.AccountDto;
import com.example.mail.dto.UserDto;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class TransactionMailListener {

    private final EmailServiceNew emailService;
    private final AccountClient accountClient;
    private final UserClient userClient;
    private final ObjectMapper objectMapper;

    public TransactionMailListener(EmailServiceNew emailService,
                                   AccountClient accountClient,
                                   UserClient userClient,
                                   ObjectMapper objectMapper) {
        this.emailService = emailService;
        this.accountClient = accountClient;
        this.userClient = userClient;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "transaction-events", groupId = "mail-service")
    public void listenTransactionEvent(String message) {
        try {
            JsonNode json = objectMapper.readTree(message);

            Long fromAccountId = json.get("fromAccountId").asLong();
            Long toAccountId = json.get("toAccountId").asLong();
            String currency = json.get("currencyCode").asText();
            String amount = json.get("amount").asText();
            String status = json.get("status").asText();

            if (!"SUCCESS".equals(status)) return;

            String transactionDateTime = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

            // Sender (Debit Alert)
            if (fromAccountId != null && fromAccountId > 0) {
                AccountDto fromAcc = accountClient.getAccountById(fromAccountId);
                if (fromAcc != null) {
                    UserDto sender = userClient.getUserById(fromAcc.getUserId());
                    if (sender != null && sender.getEmail() != null) {
                        String debitSubject = "Transaction Alert - Debit of " + currency + " " + amount;
                        String debitBody = formatDebitEmail(
                                sender.getFirstName() + " " + sender.getLastName(),
                                fromAcc.getAccountNumber(),
                                amount,
                                currency,
                                transactionDateTime
                        );

                        emailService.sendEmail(sender.getEmail(), debitSubject, debitBody);
                    }
                }
            }

            // Receiver (Credit Alert)
            if (toAccountId != null && toAccountId > 0) {
                AccountDto toAcc = accountClient.getAccountById(toAccountId);
                if (toAcc != null) {
                    UserDto receiver = userClient.getUserById(toAcc.getUserId());
                    if (receiver != null && receiver.getEmail() != null) {
                        String creditSubject = "Transaction Alert - Credit of " + currency + " " + amount;
                        String creditBody = formatCreditEmail(
                                receiver.getFirstName() + " " + receiver.getLastName(),
                                toAcc.getAccountNumber(),
                                amount,
                                currency,
                                transactionDateTime
                        );

                        emailService.sendEmail(receiver.getEmail(), creditSubject, creditBody);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String formatDebitEmail(String customerName, String accountNumber, String amount,
                                    String currency, String transactionDateTime) {
        return String.format(
                "Dear %s,\n\n" +
                        "We would like to inform you that your account has been debited as per the details mentioned below:\n\n" +
                        "Account Number: XXXXXX%s\n" +
                        "Amount Debited: %s %s\n" +
                        "Transaction Date & Time: %s\n" +
                        "Available Balance: Please check your account balance through Net Banking/Mobile Banking\n\n" +
                        "If you have not authorized this transaction, please contact our customer service immediately or visit your nearest branch.\n\n" +
                        "For your security:\n" +
                        "• Never share your PIN, Password, or OTP with anyone\n" +
                        "• Always verify transaction details before confirming\n" +
                        "• Report any suspicious activity immediately\n\n" +
                        "Thank you for banking with us.\n\n" +
                        "Regards,\n" +
                        "Customer Service Team\n" +
                        "Unbroke Bank\n\n" +
                        "Note: This is an auto-generated email. Please do not reply to this email.\n" +
                        "For any queries, please contact our customer care",
                customerName,
                accountNumber.substring(Math.max(0, accountNumber.length() - 4)),
                currency,
                amount,
                transactionDateTime
        );
    }

    private String formatCreditEmail(String customerName, String accountNumber, String amount,
                                     String currency, String transactionDateTime) {
        return String.format(
                "Dear %s,\n\n" +
                        "We are pleased to inform you that your account has been credited as per the details mentioned below:\n\n" +
                        "Account Number: XXXXXX%s\n" +
                        "Amount Credited: %s %s\n" +
                        "Transaction Date & Time: %s\n" +
                        "Available Balance: Please check your account balance through Net Banking/Mobile Banking\n\n" +
                        "If you have any queries regarding this credit, please contact our customer service or visit your nearest branch.\n\n" +
                        "Thank you for banking with us. We appreciate your continued trust in our services.\n\n" +
                        "For your account security:\n" +
                        "• Regularly monitor your account statements\n" +
                        "• Enable SMS and email alerts for all transactions\n" +
                        "• Keep your contact details updated with the bank\n\n" +
                        "Regards,\n" +
                        "Customer Service Team\n" +
                        "Unbroke Bank\n\n" +
                        "Note: This is an auto-generated email. Please do not reply to this email.\n" +
                        "For any queries, please contact our customer care",
                customerName,
                accountNumber.substring(Math.max(0, accountNumber.length() - 4)),
                currency,
                amount,
                transactionDateTime
        );
    }
}
