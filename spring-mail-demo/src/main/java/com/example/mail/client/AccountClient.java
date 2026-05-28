package com.example.mail.client;

import com.example.mail.dto.AccountDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "account-service", url = "http://localhost:8089/account-service/accounts")
public interface AccountClient {
    @GetMapping("/{accountId}")
    AccountDto getAccountById(@PathVariable("accountId") Long accountId);
}
