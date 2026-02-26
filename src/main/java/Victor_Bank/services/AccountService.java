package Victor_Bank.services;

import Victor_Bank.Exception.AccountNotFoundException;
import Victor_Bank.Exception.NegativeOpeningBalanceException;
import Victor_Bank.enums.AccountType;
import Victor_Bank.entity.Account;
import Victor_Bank.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
@Transactional
public class AccountService {


    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void createAccount(AccountType accountType, long customerId, long openingBalance) {

        if (openingBalance < 0) {
            throw new NegativeOpeningBalanceException("Opening balance cannot be negative");
        }

        Account acc = new Account(accountType, customerId, openingBalance);

        long accNo;
        Random rnd = new Random();

        do {
            accNo = 100000 + rnd.nextInt(900000);
        } while (accountRepository.existsByAccountNumber(accNo));

        acc.setAccountNumber(accNo);
        acc.setTimeOfCreation(LocalDateTime.now());
        acc.setRecentlyUsed(LocalDateTime.now());

        accountRepository.save(acc);
    }

    public Account getAccountForCustomer(long customerId, long accountNumber) {

        Optional<Account> opt = accountRepository.findByAccountNumber(accountNumber);

        if (opt.isEmpty()) {
            throw new AccountNotFoundException("Account not found");
        }

        Account acc = opt.get();

        if (acc.getCustomerId() != customerId) {
            throw new AccountNotFoundException("Account not found for this user");
        }

        return acc;
    }


    public long checkBalance(long customerId, long accountNumber) {
        Account acc = getAccountForCustomer(customerId, accountNumber);
        return acc.getBalance();
    }

    public List<Account> getCustomerAccounts(long customerId) {
        return accountRepository.findByCustomerId(customerId);
    }
}
