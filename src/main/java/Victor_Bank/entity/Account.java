package Victor_Bank.entity;

import Victor_Bank.enums.AccountType;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "account")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private Long accountNumber;

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    @Column(name = "customerId")
    private Long customerId;

    @Column(name = "balance")
    private Long balance;

    @Column(name = "timeOfCreation")
    private LocalDateTime timeOfCreation;

    @Column
    private LocalDateTime recentlyUsed;

    public Account() {}

    public Account(AccountType accountType, Long customerId, Long balance) {
        this.accountType = accountType;
        this.customerId = customerId;
        this.balance = balance;
    }

    public Long getId() { return id; }

    public Long getAccountNumber() { return accountNumber; }
    public void setAccountNumber(Long accountNumber) { this.accountNumber = accountNumber; }



    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public Long getBalance() { return balance; }
    public void setBalance(Long balance) { this.balance = balance; }

    public LocalDateTime getTimeOfCreation() { return timeOfCreation; }
    public void setTimeOfCreation(LocalDateTime timeOfCreation) { this.timeOfCreation = timeOfCreation; }

    public LocalDateTime getRecentlyUsed() { return recentlyUsed; }
    public void setRecentlyUsed(LocalDateTime recentlyUsed) { this.recentlyUsed = recentlyUsed; }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }
}
