package org.enset.ebank.web;

import org.enset.ebank.dto.AccountHistoryDto;
import org.enset.ebank.dto.BankAccountDto;
import org.enset.ebank.dto.OperationAccountDto;
import org.enset.ebank.exception.BankAccountNotFoundException;
import org.enset.ebank.service.BankAccountService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BankAccountRestController {
    private BankAccountService bankAccountService;

    public BankAccountRestController(BankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    @GetMapping("/accounts/{accountId}")
    public BankAccountDto getBankAccount(@PathVariable String accountId) throws BankAccountNotFoundException {
        return bankAccountService.getBankAccount(accountId);

    }

    @GetMapping("/accounts")
    public List<BankAccountDto> listAccounts() throws BankAccountNotFoundException {
        return bankAccountService.listBankAccounts();


    }

    @GetMapping("/accounts/{accountId}/operations")
    public List<OperationAccountDto> getHistory(@PathVariable String accountId) throws BankAccountNotFoundException {
        return bankAccountService.accountHistory(accountId);

    }

    @GetMapping("/accounts/{accountId}/pageOperations")
    public AccountHistoryDto getAccountHistory(@PathVariable String accountId, @RequestParam(name = "page",defaultValue ="0") int page, @RequestParam(name = "size",defaultValue = "5") int size) throws BankAccountNotFoundException {
        return bankAccountService.getAccountHistory(accountId,page,size);

    }
}
