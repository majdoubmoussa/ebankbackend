package org.enset.ebank.service;

import lombok.extern.slf4j.Slf4j;
import org.enset.ebank.dto.*;
import org.enset.ebank.entities.*;
import org.enset.ebank.exception.BalanceNotSufficientException;
import org.enset.ebank.exception.BankAccountNotFoundException;
import org.enset.ebank.exception.CustomerNotFoundException;
import org.enset.ebank.mappers.BankAccountMapperImpl;
import org.enset.ebank.repositories.BankAccountRepository;
import org.enset.ebank.repositories.CustomerRepository;
import org.enset.ebank.repositories.OperationAccountRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
@Transactional
@Slf4j
public class BankAccountServiceImpl implements BankAccountService{
    private CustomerRepository customerRepository;
    private BankAccountRepository bankAccountRepository;
    private OperationAccountRepository operationAccountRepository;
    private BankAccountMapperImpl dtoMapper;

    public BankAccountServiceImpl(CustomerRepository customerRepository, BankAccountRepository bankAccountRepository, OperationAccountRepository operationAccountRepository,BankAccountMapperImpl bankAccountMapperImpl) {
        this.customerRepository = customerRepository;
        this.bankAccountRepository = bankAccountRepository;
        this.operationAccountRepository = operationAccountRepository;
        this.dtoMapper = bankAccountMapperImpl;
    }


    @Override
    public CustomerDto saveCustomer(CustomerDto customerDto) {
        log.info("saveCustomer");
        Customer customer=dtoMapper.fromcustomerDto(customerDto);
        Customer savedCustomer = customerRepository.save(customer);
        CustomerDto savedCustomerDto=dtoMapper.fromcustomer(savedCustomer);
        return savedCustomerDto;
    }

    @Override
    public CustomerDto updateCustomer(CustomerDto customerDto) {
        log.info("saveCustomer");
        Customer customer=dtoMapper.fromcustomerDto(customerDto);
        Customer savedCustomer = customerRepository.save(customer);
        CustomerDto savedCustomerDto=dtoMapper.fromcustomer(savedCustomer);
        return savedCustomerDto;
    }

    @Override
    public void deleteCustomer(Long customerId) throws CustomerNotFoundException {
        customerRepository.deleteById(customerId);
    }


    @Override
    public CurrentBankAccountDto saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer not found");
        }
        CurrentAccount currentAccount= new CurrentAccount();

        currentAccount.setId(UUID.randomUUID().toString());
        currentAccount.setCreatedAt(new Date());
        currentAccount.setBalance(initialBalance);
        currentAccount.setCustomer(customer);
        currentAccount.setOverdraft(overDraft);
        CurrentAccount savedBankAccount=bankAccountRepository.save(currentAccount);

        return dtoMapper.fromCurrentBankAccount(savedBankAccount);
    }

    @Override
    public SavingBankAccountDto saveSavignBankAccount(double initialBalance, double interestRate, Long customerId) throws CustomerNotFoundException {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer not found");
        }
        SavingAccount savignAccount= new SavingAccount();

        savignAccount.setId(UUID.randomUUID().toString());
        savignAccount.setCreatedAt(new Date());
        savignAccount.setBalance(initialBalance);
        savignAccount.setCustomer(customer);
        savignAccount.setInterestRate(interestRate);
        SavingAccount savedBankAccount=bankAccountRepository.save(savignAccount);

        return dtoMapper.fromSavingBankAccount(savedBankAccount);
    }


    @Override
    public List<CustomerDto> listCustomers() {
        List<Customer> customers = customerRepository.findAll();
        List<CustomerDto> customerDtos=customers.stream().map(cust->dtoMapper.fromcustomer(cust)).collect(Collectors.toList());

        return customerDtos;
    }

    @Override
    public CustomerDto getCustomer(Long customerId) throws CustomerNotFoundException {
        Customer customer=customerRepository.findById(customerId).orElseThrow(()->new CustomerNotFoundException("Customer not found"));
        return dtoMapper.fromcustomer(customer);
    }

    @Override
    public BankAccountDto getBankAccount(String accountId) throws BankAccountNotFoundException {
        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                .orElseThrow(()->new BankAccountNotFoundException("BankAccount Not Found"));
        if (bankAccount instanceof SavingAccount) {
            SavingAccount savingAccount = (SavingAccount) bankAccount;
            return dtoMapper.fromSavingBankAccount(savingAccount);
        } else {
            CurrentAccount currentAccount= (CurrentAccount) bankAccount;
            return dtoMapper.fromCurrentBankAccount(currentAccount);
        }


    }

    @Override
    public void debit(String accountId, double amount, String description) throws BankAccountNotFoundException, BalanceNotSufficientException {
        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                .orElseThrow(()->new BankAccountNotFoundException("BankAccount Not Found"));
        if (bankAccount.getBalance() < amount) {
            throw new BalanceNotSufficientException("Balance Not Sufficient");

        }
        OperationAccount operationAccount=new OperationAccount();
        operationAccount.setType(OperationType.DEBIT);
        operationAccount.setAmount(amount);
        operationAccount.setDescription(description);
        operationAccount.setOperationDate(new Date());
        operationAccount.setBankAccount(bankAccount);
        operationAccountRepository.save(operationAccount);
        bankAccount.setBalance(bankAccount.getBalance() - amount);
        bankAccountRepository.save(bankAccount);

    }

    @Override
    public void credit(String accountId, double amount, String description) throws BankAccountNotFoundException {
        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                .orElseThrow(()->new BankAccountNotFoundException("BankAccount Not Found"));

        OperationAccount operationAccount=new OperationAccount();
        operationAccount.setType(OperationType.CREDIT);
        operationAccount.setAmount(amount);
        operationAccount.setDescription(description);
        operationAccount.setOperationDate(new Date());
        operationAccount.setBankAccount(bankAccount);
        operationAccountRepository.save(operationAccount);
        bankAccount.setBalance(bankAccount.getBalance() + amount);
        bankAccountRepository.save(bankAccount);

    }

    @Override
    public void transfer(String accountIdSource, String accountIdDestination, double amount) throws BankAccountNotFoundException, BalanceNotSufficientException {
        debit(accountIdSource,amount,"transfert");
        credit(accountIdDestination,amount,"transfert");

    }


    @Override
    public List<BankAccountDto> listBankAccounts() {
        List<BankAccount> bankAccounts= bankAccountRepository.findAll();
        List<BankAccountDto> bankAccountDtos=bankAccounts.stream().map(bankAccount -> {
            if (bankAccount instanceof SavingAccount) {
                SavingAccount savingAccount = (SavingAccount) bankAccount;
                return dtoMapper.fromSavingBankAccount(savingAccount);
            } else {
                CurrentAccount currentAccount = (CurrentAccount) bankAccount;
                return dtoMapper.fromCurrentBankAccount(currentAccount);
            }
        }).collect(Collectors.toList());
        return bankAccountDtos;
    }

    @Override
    public List<OperationAccountDto> accountHistory(String accountId) throws BankAccountNotFoundException {
        List<OperationAccount> operationAccounts= operationAccountRepository.findByBankAccountId(accountId);
        List<OperationAccountDto> operationAccountDtos=operationAccounts.stream().map(op->dtoMapper.fromOperationAccount(op)).collect(Collectors.toList());
        return operationAccountDtos;

    }

    @Override
    public AccountHistoryDto getAccountHistory(String accountId, int page, int size) throws BankAccountNotFoundException {
        BankAccount bankAccount=bankAccountRepository.findById(accountId).orElse(null);
        if (bankAccount==null) {
            throw new BankAccountNotFoundException("Bank account not found");
        }
        Page<OperationAccount> operationAccounts =operationAccountRepository.findByBankAccountId(accountId, PageRequest.of(page, size));
        AccountHistoryDto accountHistoryDto=new AccountHistoryDto();
        accountHistoryDto.setAccountId(bankAccount.getId());
        accountHistoryDto.setOperationAccountsDtos(operationAccounts.stream().map(op->dtoMapper.fromOperationAccount(op)).collect(Collectors.toList()));
        accountHistoryDto.setBalance(bankAccount.getBalance());
        accountHistoryDto.setCurrentPage(page);
        accountHistoryDto.setPageSize(size);
        accountHistoryDto.setTotalPages(operationAccounts.getTotalPages());

        return accountHistoryDto;
    }

    @Override
    public List<CustomerDto> searchCustomers(String keyword) {
        List<Customer> customers=customerRepository.searchCustomers(keyword);
        List<CustomerDto> customerDtos=customers.stream().map(cust->dtoMapper.fromcustomer(cust)).collect(Collectors.toList());

        return customerDtos;
    }
}
