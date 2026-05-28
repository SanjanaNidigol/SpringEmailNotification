package com.example.mail.client;

import com.example.mail.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service", url = "http://localhost:8089/user-service/users")
public interface UserClient {
    @GetMapping("/{userId}")
    UserDto getUserById(@PathVariable("userId") Long userId);
}
