package Victor_Bank.ui;

import Victor_Bank.Exception.AccountNotFoundException;
import Victor_Bank.Exception.NegativeOpeningBalanceException;
import Victor_Bank.Exception.TransactionNotFoundException;
import Victor_Bank.entity.Account;
import Victor_Bank.entity.Transaction;
import Victor_Bank.enums.AccountType;
import Victor_Bank.services.AccountService;
import Victor_Bank.services.TransactionService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class Helper {

    private final AccountService accountService;

    private final TransactionService transactionService;

    public Helper(AccountService accountService, TransactionService transactionService) {
        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    public void displayAccounts(long customerId) {
        try {
            List<Account> accounts = accountService.getCustomerAccounts(customerId);

            if (accounts == null || accounts.isEmpty()) {
                System.out.println("No accounts have been created.");
            }
            else {
                for (Account a : accounts) {
                    System.out.println("AccNo: " + a.getAccountNumber() + "  Balance: " + a.getBalance());
                }
            }

        } catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayTransactions(long customerId, long accountNumber) {
        try {

            accountService.getAccountForCustomer(customerId, accountNumber);

            List<Transaction> transactions =
                    transactionService.getTransactions(accountNumber);

            if (transactions == null || transactions.isEmpty()) {
                System.out.println("No transactions found for this account.");
            } else {
                for (Transaction t : transactions) {
                    System.out.println(
                            t.getType() + " " + t.getAmount() + " at " + t.getTimestamp()
                    );
                }
            }

        } catch (TransactionNotFoundException | AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public void handleViewBalance(Scanner scanner, AccountService accountService, long customerId) {
        try {
            System.out.print("Account number: ");
            long accNo = scanner.nextLong();

            long balance =
                    this.accountService.checkBalance(customerId, accNo);

            System.out.println("Balance = " + balance);

        } catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    public void handleCreateAccount(Scanner scanner, long customerId) {

        try {
            System.out.print("Account type(SAVINGS/CURRENT): ");
            String input = scanner.next().toUpperCase();

            System.out.print("Initial deposit: ");
            long init = scanner.nextLong();
            AccountType type = AccountType.valueOf(input);
            accountService.createAccount(type, customerId, init);
            System.out.println("Account created");

        } catch (NegativeOpeningBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid type: Only SAVINGS or CURRENT allowed.");
        }
    }

}
