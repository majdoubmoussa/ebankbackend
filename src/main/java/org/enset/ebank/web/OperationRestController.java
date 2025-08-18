package org.enset.ebank.web;

import lombok.AllArgsConstructor;
import org.enset.ebank.dto.CreditDto;
import org.enset.ebank.exception.BankAccountNotFoundException;
import org.enset.ebank.service.BankAccountService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class OperationRestController {
    private BankAccountService bankAccountService;

    @PostMapping("/operation")
    public CreditDto createCredit(@RequestBody CreditDto creditDto) throws BankAccountNotFoundException {
        String accountId = creditDto.getAccountId();
        double amount = creditDto.getAmount();
        String description = creditDto.getDescription();
        bankAccountService.credit(accountId,amount,description);
        return creditDto;
    }
}
