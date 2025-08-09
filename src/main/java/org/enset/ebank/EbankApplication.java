package org.enset.ebank;

import org.enset.ebank.dto.CustomerDto;
import org.enset.ebank.entities.*;
import org.enset.ebank.exception.BalanceNotSufficientException;
import org.enset.ebank.exception.BankAccountNotFoundException;
import org.enset.ebank.exception.CustomerNotFoundException;
import org.enset.ebank.repositories.BankAccountRepository;
import org.enset.ebank.repositories.CustomerRepository;
import org.enset.ebank.repositories.OperationAccountRepository;
import org.enset.ebank.service.BankAccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.UUID;
import java.util.stream.Stream;

@SpringBootApplication
public class EbankApplication {

    public static void main(String[] args) {
        SpringApplication.run(EbankApplication.class, args);
    }





}
