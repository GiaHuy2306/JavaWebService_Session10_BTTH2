package com.btth2.service;

import com.btth2.model.dto.CreateAccountRequest;
import com.btth2.model.entity.UserAccount;

public interface AccountService {
    UserAccount createUserAccount(CreateAccountRequest request);
}
