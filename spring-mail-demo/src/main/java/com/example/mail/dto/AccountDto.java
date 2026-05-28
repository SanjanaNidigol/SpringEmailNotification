package com.example.mail.dto;

import lombok.Data;

@Data
public class AccountDto {
    private Long accountId;
    private String accountNumber;
    private String accountType;
    private String currencyCode;
    private Long userId;
}
