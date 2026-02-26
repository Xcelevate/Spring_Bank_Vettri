package Victor_Bank.repository;

import Victor_Bank.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByFromAccountOrToAccount(
            Long fromAccount,
            Long toAccount
    );
}
