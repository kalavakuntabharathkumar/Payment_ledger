package dev.portfolio.ledger.repo;
import dev.portfolio.ledger.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AccountRepository extends JpaRepository<Account,String> {}
