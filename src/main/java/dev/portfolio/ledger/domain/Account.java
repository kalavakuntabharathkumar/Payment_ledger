package dev.portfolio.ledger.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="accounts")
public class Account {
 @Id @Column(length=64) private String id;
 @Column(nullable=false, precision=19, scale=4) private BigDecimal balance = BigDecimal.ZERO;
 protected Account() {}
 public Account(String id, BigDecimal openingBalance) { this.id=id; this.balance=openingBalance; }
 public String getId(){return id;} public BigDecimal getBalance(){return balance;}
 public void debit(BigDecimal amount){ if(balance.compareTo(amount)<0) throw new IllegalArgumentException("Insufficient funds"); balance=balance.subtract(amount); }
 public void credit(BigDecimal amount){balance=balance.add(amount);}
}
