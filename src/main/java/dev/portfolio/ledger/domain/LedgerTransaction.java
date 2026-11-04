package dev.portfolio.ledger.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity @Table(name="ledger_transactions", uniqueConstraints=@UniqueConstraint(columnNames="idempotency_key"))
public class LedgerTransaction {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="idempotency_key", nullable=false, length=100) private String idempotencyKey;
 @Column(nullable=false) private String debitAccount;
 @Column(nullable=false) private String creditAccount;
 @Column(nullable=false, precision=19, scale=4) private BigDecimal amount;
 @Column(nullable=false) private Instant createdAt;
 protected LedgerTransaction(){}
 public LedgerTransaction(String key,String debit,String credit,BigDecimal amount){this.idempotencyKey=key;this.debitAccount=debit;this.creditAccount=credit;this.amount=amount;this.createdAt=Instant.now();}
 public Long getId(){return id;} public String getIdempotencyKey(){return idempotencyKey;} public String getDebitAccount(){return debitAccount;} public String getCreditAccount(){return creditAccount;} public BigDecimal getAmount(){return amount;} public Instant getCreatedAt(){return createdAt;}
}
