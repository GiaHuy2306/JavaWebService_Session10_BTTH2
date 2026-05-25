package com.btth2.controller;

import com.btth2.model.dto.CreateAccountRequest;
import com.btth2.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<?> createAccount(
            @RequestBody CreateAccountRequest request
    ) {

        return ResponseEntity.ok(
                accountService.createUserAccount(request)
        );
    }

}
