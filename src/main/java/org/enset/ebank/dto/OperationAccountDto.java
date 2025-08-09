package org.enset.ebank.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.enset.ebank.entities.BankAccount;
import org.enset.ebank.entities.OperationType;

import java.util.Date;


@Data

public class OperationAccountDto {

    private Long id;
    private Date operationDate;
    private double amount;

    private OperationType type;

    private String description;


}
