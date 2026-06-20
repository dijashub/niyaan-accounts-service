package com.niyaan.accounts.service;

import com.niyaan.accounts.dto.AccountDto;

import java.util.List;

public interface AccountService {

    List<AccountDto> getAllAccounts();

    AccountDto getAccountById(Long id);
}
