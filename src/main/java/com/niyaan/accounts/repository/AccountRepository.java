package com.niyaan.accounts.repository;

import com.niyaan.accounts.model.Account;
import com.niyaan.accounts.model.Address;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AccountRepository {

    private static final List<Account> ACCOUNTS = List.of(
            new Account(1L, "Alice Johnson", "Acme Ltd",
                    new Address("London", "EC1A 1BB", "United Kingdom")),
            new Account(2L, "Bob Smith", "TechCorp Inc",
                    new Address("Manchester", "M1 1AE", "United Kingdom")),
            new Account(3L, "Carol White", "Niyaan Solutions",
                    new Address("Edinburgh", "EH1 1YZ", "United Kingdom")),
            new Account(4L, "David Brown", "Innovate UK",
                    new Address("Birmingham", "B1 1BB", "United Kingdom")),
            new Account(5L, "Eva Martinez", "GlobalTech",
                    new Address("Dublin", "D01 F5P2", "Ireland"))
    );

    public List<Account> findAll() {
        return ACCOUNTS;
    }

    public Optional<Account> findById(Long id) {
        return ACCOUNTS.stream()
                .filter(a -> a.id().equals(id))
                .findFirst();
    }
}
