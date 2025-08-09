package org.enset.ebank.mappers;

import org.enset.ebank.dto.CurrentBankAccountDto;
import org.enset.ebank.dto.CustomerDto;
import org.enset.ebank.dto.OperationAccountDto;
import org.enset.ebank.dto.SavingBankAccountDto;
import org.enset.ebank.entities.CurrentAccount;
import org.enset.ebank.entities.Customer;
import org.enset.ebank.entities.OperationAccount;
import org.enset.ebank.entities.SavingAccount;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class BankAccountMapperImpl {
    public CustomerDto fromcustomer(Customer customer) {
        CustomerDto customerDto = new CustomerDto();
        BeanUtils.copyProperties(customer, customerDto);
        //customerDto.setId(customer.getId());
        //customerDto.setName(customer.getName());
        //customerDto.setEmail(customer.getEmail());
        return customerDto;
    }

    public Customer fromcustomerDto(CustomerDto customerDto) {
        Customer customer = new Customer();
        BeanUtils.copyProperties(customerDto, customer);
        //customer.setId(customerDto.getId());
        //customer.setName(customerDto.getName());
        //customer.setEmail(customerDto.getEmail());
        return customer;
    }

    public SavingBankAccountDto fromSavingBankAccount(SavingAccount savingAccount) {
        SavingBankAccountDto savingBankAccountDto = new SavingBankAccountDto();
        BeanUtils.copyProperties(savingAccount, savingBankAccountDto);
        savingBankAccountDto.setCustomerDto(fromcustomer(savingAccount.getCustomer()));
        savingBankAccountDto.setType(savingAccount.getClass().getSimpleName());
        return savingBankAccountDto;
    }

    public SavingAccount fromSavingBankAccountDto(SavingBankAccountDto savingBankAccountDto) {
        SavingAccount savingAccount = new SavingAccount();
        BeanUtils.copyProperties(savingBankAccountDto, savingAccount);
        savingAccount.setCustomer(fromcustomerDto(savingBankAccountDto.getCustomerDto()));
        return savingAccount;
    }

    public CurrentBankAccountDto fromCurrentBankAccount(CurrentAccount currentAccount) {
        CurrentBankAccountDto currentBankAccountDto = new CurrentBankAccountDto();
        BeanUtils.copyProperties(currentAccount, currentBankAccountDto);
        currentBankAccountDto.setCustomerDto(fromcustomer(currentAccount.getCustomer()));
        currentBankAccountDto.setType(currentAccount.getClass().getSimpleName());
        return currentBankAccountDto;
    }

    public CurrentAccount fromCurrentBankAccountDto(CurrentBankAccountDto currentBankAccountDto) {
        CurrentAccount currentAccount = new CurrentAccount();
        BeanUtils.copyProperties(currentBankAccountDto, currentAccount);
        currentAccount.setCustomer(fromcustomerDto(currentBankAccountDto.getCustomerDto()));
        return currentAccount;
    }

    public OperationAccountDto fromOperationAccount(OperationAccount operationAccount) {
        OperationAccountDto operationAccountDto = new OperationAccountDto();
        BeanUtils.copyProperties(operationAccount, operationAccountDto);
        return operationAccountDto;
    }
}
