package com.niyaan.accounts.service;

import com.niyaan.accounts.dto.AccountDto;
import com.niyaan.accounts.dto.AddressDto;
import com.niyaan.accounts.exception.AccountNotFoundException;
import com.niyaan.accounts.model.Account;
import com.niyaan.accounts.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public AccountDto getAccountById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
        return toDto(account);
    }

    private AccountDto toDto(Account account) {
        AddressDto addressDto = new AddressDto(
                account.address().city(),
                account.address().postcode(),
                account.address().country()
        );
        return new AccountDto(account.id(), account.name(), account.company(), addressDto);
    }
}
