package org.enset.ebank.repositories;

import org.enset.ebank.entities.OperationAccount;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OperationAccountRepository extends JpaRepository<OperationAccount, Long> {
     List<OperationAccount> findByBankAccountId(String accountId);

     Page<OperationAccount> findByBankAccountId(String accountId, Pageable pageable);
}
