package org.sid.bank_account_service.service;

import jakarta.transaction.Transactional;
import org.sid.bank_account_service.dto.BankAccountRequestDTO;
import org.sid.bank_account_service.dto.BankAccountResponseDTO;
import org.sid.bank_account_service.entities.BankAccount;
import org.sid.bank_account_service.mappers.AccountMapper;
import org.sid.bank_account_service.repositories.BankAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {
private BankAccountRepository bankAccountRepository;
@Autowired
private AccountMapper accountMapper;
    @Override
    public BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountDTO){

        BankAccount bankAccount = BankAccount.builder()
            .id(UUID.randomUUID().toString())
            .createAt(new Date())
            .balance(bankAccountDTO.getBalance())
            .type(bankAccountDTO.getType())
            .currency(bankAccountDTO.getCurrency())
            .build();
    BankAccount saveBankAccount =bankAccountRepository.save(bankAccount);
    BankAccountResponseDTO bankAccountResponseDTO =  BankAccountResponseDTO.builder()
            .id(saveBankAccount.getId())
            .type(saveBankAccount.getType())
            .currency(saveBankAccount.getCurrency())
            .balance(saveBankAccount.getBalance())
            .createAt(saveBankAccount.getCreateAt())
            .build();
    accountMapper.fromBankAccount(saveBankAccount);
    return bankAccountResponseDTO;
}
}
