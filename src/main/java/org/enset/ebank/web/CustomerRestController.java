package org.enset.ebank.web;

import jakarta.websocket.server.PathParam;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.enset.ebank.dto.CustomerDto;
import org.enset.ebank.entities.Customer;
import org.enset.ebank.exception.CustomerNotFoundException;
import org.enset.ebank.service.BankAccountService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@Slf4j
@CrossOrigin("*")
public class CustomerRestController {
    private BankAccountService bankAccountService;


    @GetMapping("/customers")
    @PreAuthorize("hasAuthority('ROLE_USER')")

    public List<CustomerDto> customers() {

        return bankAccountService.listCustomers();
    }

    @GetMapping("/customers/search")
    @PreAuthorize("hasAuthority('ROLE_USER')")

    public List<CustomerDto> searchCustomers(@RequestParam(name = "keyword",defaultValue = "") String keyword) {

        return bankAccountService.searchCustomers("%"+keyword+"%");
    }

    @GetMapping("/customers/{id}")
    @PreAuthorize("hasAuthority('ROLE_USER')")

    public CustomerDto getCustomer(@PathVariable(name = "id") Long customerId) throws CustomerNotFoundException {
        return bankAccountService.getCustomer(customerId);
    }

    @PostMapping("/customers")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")


    public CustomerDto saveCustomer(@RequestBody CustomerDto customerDto) {

        return bankAccountService.saveCustomer(customerDto);
    }

    @PutMapping("/customers/{customerId}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")

    public CustomerDto updateCustomer(@PathVariable Long customerId,@RequestBody CustomerDto customerDto) {
        customerDto.setId(customerId);
        return bankAccountService.updateCustomer(customerDto);
    }

    @DeleteMapping("/customers/{customerId}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")

    public void deleteCustomer(@PathVariable(name = "customerId") Long customerId) throws CustomerNotFoundException {
        bankAccountService.deleteCustomer(customerId);

    }

}
