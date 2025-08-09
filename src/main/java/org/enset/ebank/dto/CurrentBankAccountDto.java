package org.enset.ebank.dto;

import lombok.Data;
import org.enset.ebank.entities.AccountStatus;

import java.util.Date;


@Data
public class CurrentBankAccountDto extends BankAccountDto {

    private String id;
    private double balance;
    private Date CreatedAt;
    private AccountStatus status;
    private CustomerDto customerDto;
    private double overDraft;


}
