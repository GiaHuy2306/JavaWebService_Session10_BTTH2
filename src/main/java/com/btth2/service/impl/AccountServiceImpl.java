package com.btth2.service.impl;

import com.btth2.model.dto.CreateAccountRequest;
import com.btth2.model.entity.User;
import com.btth2.model.entity.UserAccount;
import com.btth2.repository.UserAccountRepository;
import com.btth2.repository.UserRepository;
import com.btth2.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository userAccountRepository;

    @Override
    public UserAccount createUserAccount(CreateAccountRequest request) {
        User user = userRepository.findById(request.getUserId()).orElseThrow();

        UserAccount account = new UserAccount();
        account.setUser(user);
        account.setBalance(request.getBalance());
        return userAccountRepository.save(account);
    }
}
