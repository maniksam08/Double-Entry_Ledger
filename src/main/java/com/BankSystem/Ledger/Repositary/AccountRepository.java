package com.BankSystem.Ledger.Repositary;

import com.BankSystem.Ledger.model.Account;
import com.BankSystem.Ledger.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {
    List<Account> findAllByUser(User user);
    Optional<Account> findByName(String name);
}