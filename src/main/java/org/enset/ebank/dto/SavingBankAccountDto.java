package org.enset.ebank.dto;

import jakarta.persistence.*;
import lombok.Data;
import org.enset.ebank.entities.AccountStatus;
import org.enset.ebank.entities.Customer;

import java.util.Date;


@Data
public class SavingBankAccountDto extends BankAccountDto {

    private String id;
    private double balance;
    private Date CreatedAt;
    private AccountStatus status;
    private CustomerDto customerDto;
    private double interestRate;


}
