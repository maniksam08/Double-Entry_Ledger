package com.BankSystem.Ledger.service;

import com.BankSystem.Ledger.dto.Auditresponse;

import java.util.UUID;

public interface AdminService {
    Auditresponse audit(UUID accountId);
}
