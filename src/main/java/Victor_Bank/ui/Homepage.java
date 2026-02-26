package Victor_Bank.ui;

import Victor_Bank.Exception.AccountNotFoundException;
import Victor_Bank.Exception.InValidCredentialsException;
import Victor_Bank.services.AccountService;
import Victor_Bank.services.CustomerService;
import Victor_Bank.services.LoginService;
import Victor_Bank.services.TransactionService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Homepage {

    private final CustomerService customerService;

    private final LoginService loginService;

    private final AccountService accountService;

    private final TransactionService transactionService;

    private final Helper helper;

    public Homepage(CustomerService customerService, LoginService loginService, AccountService accountService, TransactionService transactionService, Helper helper) {
        this.customerService = customerService;
        this.loginService = loginService;
        this.accountService = accountService;
        this.transactionService = transactionService;
        this.helper = helper;
    }

    public void showMenu(Scanner scanner) {

        while (true) {
            System.out.println("\n=== Victor Bank ===");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");

            int choice;

            while (true) {
                System.out.print("Choice: ");
                String input = scanner.next();
                try {
                    choice = Integer.parseInt(input);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input — enter a number.");
                }
            }

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Name: ");
                        String name = scanner.next();

                        System.out.print("Password: ");
                        String password = scanner.next();

                        if (loginService.login(name, password)) {
                            long cid = customerService.getCustomerProfile(name).getId();
                            accountMenu(scanner, cid);
                        }

                    } catch (InValidCredentialsException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Name: ");
                        String name = scanner.next();

                        System.out.print("Email: ");
                        String email = scanner.next();

                        System.out.print("Password: ");
                        String password = scanner.next();

                        customerService.createCustomer(name, email, password);
                        System.out.println("Customer created successfully");

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Thank you for Visiting Victor Bank");
                    System.out.println("Come again 🙏🙏🙏");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public void accountMenu(Scanner scanner, long customerId) {

        while (true) {
            System.out.println("\n=== Dashboard ===");
            System.out.println("1. View My Accounts");
            System.out.println("2. Create Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. View Balance");
            System.out.println("7. View Transactions");
            System.out.println("8. Logout");

            int choice;

            while (true) {
                System.out.print("Choice: ");
                String input = scanner.next();
                try {
                    choice = Integer.parseInt(input);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input — enter a number.");
                }
            }

            switch (choice) {

                case 1:
                    helper.displayAccounts(customerId);
                    break;

                case 2:
                    helper.handleCreateAccount(scanner, customerId);
                    break;

                case 3:
                    try {
                    System.out.print("Account number: ");
                    long acc = scanner.nextLong();

                    System.out.print("Amount: ");
                    long amount = scanner.nextLong();
                    transactionService.deposit(customerId, acc, amount);
                    }
                    catch (IllegalArgumentException | AccountNotFoundException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Account number: ");
                        long acc = scanner.nextLong();

                        System.out.print("Amount: ");
                        long amount = scanner.nextLong();
                        transactionService.withdraw(customerId, acc, amount);
                    }
                    catch (IllegalArgumentException | AccountNotFoundException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    try {
                        System.out.print("From account: ");
                        long fromAcc = scanner.nextLong();

                        System.out.print("To account: ");
                        long toAcc = scanner.nextLong();

                        System.out.print("Amount: ");
                        long transferAmount = scanner.nextLong();

                        transactionService.transfer(customerId, fromAcc, toAcc, transferAmount);
                    }
                    catch (IllegalArgumentException | AccountNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 6:
                    helper.handleViewBalance(scanner, accountService, customerId);
                    break;

                case 7:
                    System.out.print("Account number: ");
                    long acc = scanner.nextLong();
                    helper.displayTransactions(customerId, acc);
                    break;

                case 8:
                    System.out.println("Logged out");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
