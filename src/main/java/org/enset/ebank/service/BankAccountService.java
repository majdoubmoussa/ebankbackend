package org.enset.ebank.service;

import org.enset.ebank.dto.*;
import org.enset.ebank.entities.BankAccount;
import org.enset.ebank.entities.CurrentAccount;
import org.enset.ebank.entities.Customer;
import org.enset.ebank.entities.SavingAccount;
import org.enset.ebank.exception.BalanceNotSufficientException;
import org.enset.ebank.exception.BankAccountNotFoundException;
import org.enset.ebank.exception.CustomerNotFoundException;

import java.util.List;

public interface BankAccountService {
    CustomerDto saveCustomer(CustomerDto customerDto);

    CustomerDto updateCustomer(CustomerDto customerDto);

    void deleteCustomer(Long customerId) throws CustomerNotFoundException;

    CurrentBankAccountDto saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException;
    SavingBankAccountDto saveSavignBankAccount(double initialBalance, double interestRate, Long customerId) throws CustomerNotFoundException;
    List<CustomerDto> listCustomers();

    CustomerDto getCustomer(Long customerId) throws CustomerNotFoundException;

    BankAccountDto getBankAccount(String accountId) throws BankAccountNotFoundException;
    void debit(String accountId, double amount,String description) throws BankAccountNotFoundException, BalanceNotSufficientException;
    void credit(String accountId, double amount,String description) throws BankAccountNotFoundException;
    void transfer(String accountIdSource,String accountIdDestination, double amount) throws BankAccountNotFoundException, BalanceNotSufficientException;

    List<BankAccountDto> listBankAccounts();

    List<OperationAccountDto> accountHistory(String accountId) throws BankAccountNotFoundException;

    AccountHistoryDto getAccountHistory(String accountId, int page, int size) throws BankAccountNotFoundException;

    List<CustomerDto> searchCustomers(String keyword);
}
