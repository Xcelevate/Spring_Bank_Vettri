package Victor_Bank.repository;

import Victor_Bank.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(Long accountNumber);

    List<Account> findByCustomerId(Long customerId);

    boolean existsByAccountNumber(Long accountNumber);
}
