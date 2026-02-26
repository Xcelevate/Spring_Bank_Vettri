package Victor_Bank.services;

import Victor_Bank.enums.TransactionType;
import Victor_Bank.repository.AccountRepository;
import Victor_Bank.repository.TransactionRepository;
import Victor_Bank.Exception.AccountNotFoundException;
import Victor_Bank.Exception.TransactionNotFoundException;
import Victor_Bank.entity.Account;
import Victor_Bank.entity.Transaction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;

    private final TransactionRepository transactionRepository;

    private final AccountService accountService;

    public TransactionService(AccountRepository accountRepository, TransactionRepository transactionRepository, AccountService accountService) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.accountService = accountService;
    }

    @Transactional
    public void deposit(long customerId, long accountNumber, long amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }

        Account acc = accountService.getAccountForCustomer(customerId, accountNumber);

        acc.setBalance(acc.getBalance() + amount);
        acc.setRecentlyUsed(LocalDateTime.now());
        accountRepository.save(acc);

        Transaction t = new Transaction();
        t.setFromAccount(accountNumber);
        t.setToAccount(accountNumber);
        t.setAmount((double) amount);
        t.setType(TransactionType.DEPOSIT);
        t.setTimestamp(LocalDateTime.now());

        transactionRepository.save(t);

        System.out.println("Deposit successful");
    }


    @Transactional
    public void withdraw(long customerId, long accountNumber, long amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        Account acc = accountService.getAccountForCustomer(customerId, accountNumber);

        if (acc.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        acc.setRecentlyUsed(LocalDateTime.now());
        accountRepository.save(acc);

        Transaction t = new Transaction();
        t.setFromAccount(accountNumber);
        t.setToAccount(accountNumber);
        t.setAmount((double) amount);
        t.setType(TransactionType.WITHDRAW);
        t.setTimestamp(LocalDateTime.now());

        transactionRepository.save(t);

        System.out.println("Withdrawal successful");
    }


    @Transactional
    public void transfer(long customerId, long fromAccNum, long toAccNum, long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }

        Account fromAcc = accountService.getAccountForCustomer(customerId, fromAccNum);

        Optional<Account> toAccOpt = accountRepository.findByAccountNumber(toAccNum);

        if (toAccOpt.isEmpty()) {
            throw new AccountNotFoundException("Receiver account not found");
        }

        Account toAcc = toAccOpt.get();

        if (fromAcc.getBalance() < amount) {
            System.out.println("Insufficient balance");
            return;
        }

        fromAcc.setBalance(fromAcc.getBalance() - amount);
        toAcc.setBalance(toAcc.getBalance() + amount);

        fromAcc.setRecentlyUsed(LocalDateTime.now());
        toAcc.setRecentlyUsed(LocalDateTime.now());

        accountRepository.save(fromAcc);
        accountRepository.save(toAcc);

        Transaction t = new Transaction();
        t.setFromAccount((long) fromAccNum);
        t.setToAccount((long) toAccNum);
        t.setAmount((double) amount);
        t.setType(TransactionType.TRANSFER);
        t.setTimestamp(LocalDateTime.now());

        transactionRepository.save(t);

        System.out.println("Transfer successful");
    }


    public List<Transaction> getTransactions(long accountNumber) {

        List<Transaction> list =
                transactionRepository.findByFromAccountOrToAccount((long) accountNumber, (long) accountNumber);

        if (list == null || list.isEmpty()) {
            throw new TransactionNotFoundException(
                    "No transactions found for account: " + accountNumber
            );
        }

        return list;
    }
}
