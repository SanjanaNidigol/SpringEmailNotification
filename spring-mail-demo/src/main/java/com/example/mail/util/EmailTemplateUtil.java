//package com.example.mail.util;
//
//import java.time.format.DateTimeFormatter;
//
//public class EmailTemplateUtil {
//
//    private static final DateTimeFormatter DATE_TIME_FORMATTER =
//            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
//
//    // ✅ Welcome mail
//    public static String getWelcomeSubject() {
//        return "Welcome to NewBank – Your Trusted Banking Partner";
//    }
//
//    public static String getWelcomeBody(String firstName, String lastName) {
//        return String.format(
//                "Dear %s %s,\n\n" +
//                        "Welcome to NewBank! We are delighted to have you onboard.\n\n" +
//                        "Your account has been successfully registered with us. " +
//                        "You can now enjoy a wide range of secure and convenient banking services including " +
//                        "online banking, UPI payments, and instant fund transfers.\n\n" +
//                        "For your safety:\n" +
//                        "• Never share your OTP, MPIN, or password with anyone\n" +
//                        "• Always verify the transaction details before proceeding\n" +
//                        "• Contact customer care immediately if you suspect any unauthorized activity\n\n" +
//                        "Thank you for choosing NewBank.\n\nWarm Regards,\nTeam NewBank",
//                firstName, lastName
//        );
//    }
//
//    // ✅ Account creation mail
//    public static String getAccountCreationSubject() {
//        return "NewBank – Your Account Has Been Created Successfully";
//    }
//
//    public static String getAccountCreationBody(String firstName, String lastName,
//                                                String accountNumber, String accountType,
//                                                java.time.LocalDateTime dateTime) {
//        return String.format(
//                "Dear %s %s,\n\n" +
//                        "We are pleased to inform you that your new account has been created successfully.\n\n" +
//                        "Account Number: XXXX%s\n" +
//                        "Account Type: %s\n" +
//                        "Date: %s\n\n" +
//                        "You can now start transacting with your account through Net Banking, Mobile Banking, or UPI.\n\n" +
//                        "For your security:\n" +
//                        "• Keep your login credentials confidential\n" +
//                        "• Register for SMS and Email alerts\n" +
//                        "• Update your mobile number and email address regularly\n\n" +
//                        "Thank you for banking with us.\n\nWarm Regards,\nTeam NewBank",
//                firstName, lastName,
//                accountNumber.substring(accountNumber.length() - 4),
//                accountType,
//                dateTime.format(DATE_TIME_FORMATTER)
//        );
//    }
//
//    // ✅ Debit alert
//    public static String getDebitSubject(String amount, String currency, String accountNumber) {
//        return "Debit of " + currency + " " + amount + " from A/c **"
//                + accountNumber.substring(accountNumber.length() - 4);
//    }
//
//    public static String getDebitBody(String firstName, String lastName,
//                                      String accountNumber, String amount, String currency,
//                                      java.time.LocalDateTime dateTime,
//                                      String txnRefNo, String beneficiary) {
//        return String.format(
//                "Dear %s %s,\n\n" +
//                        "Rs.%s has been debited from your account **%s on %s.\n\n" +
//                        "Transaction Details:\n" +
//                        "UPI Reference No: %s\n" +
//                        "Beneficiary: %s\n" +
//                        "Amount: Rs.%s\n" +
//                        "Status: SUCCESS\n\n" +
//                        "If you did not authorize this transaction, please report it immediately " +
//                        "by calling our customer care or visiting your nearest branch.\n\n" +
//                        "Warm Regards,\nTeam NewBank",
//                firstName, lastName,
//                amount,
//                accountNumber.substring(accountNumber.length() - 4),
//                dateTime.format(DATE_TIME_FORMATTER),
//                txnRefNo,
//                beneficiary,
//                amount
//        );
//    }
//
//    // ✅ Credit alert
//    public static String getCreditSubject(String amount, String currency, String accountNumber) {
//        return "Credit of " + currency + " " + amount + " to A/c **"
//                + accountNumber.substring(accountNumber.length() - 4);
//    }
//
//    public static String getCreditBody(String firstName, String lastName,
//                                       String accountNumber, String amount, String currency,
//                                       java.time.LocalDateTime dateTime,
//                                       String txnRefNo, String sender) {
//        return String.format(
//                "Dear %s %s,\n\n" +
//                        "Rs.%s has been credited to your account **%s on %s.\n\n" +
//                        "Transaction Details:\n" +
//                        "UPI Reference No: %s\n" +
//                        "Sender: %s\n" +
//                        "Amount: Rs.%s\n" +
//                        "Status: SUCCESS\n\n" +
//                        "Thank you for banking with us.\n\nWarm Regards,\nTeam NewBank",
//                firstName, lastName,
//                amount,
//                accountNumber.substring(accountNumber.length() - 4),
//                dateTime.format(DATE_TIME_FORMATTER),
//                txnRefNo,
//                sender,
//                amount
//        );
//    }
//}
