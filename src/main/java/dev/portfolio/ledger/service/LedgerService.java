package dev.portfolio.ledger.service;
import dev.portfolio.ledger.domain.*;
import dev.portfolio.ledger.repo.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.Optional;
@Service
public class LedgerService {
 private final AccountRepository accounts; private final LedgerTransactionRepository transactions;
 public LedgerService(AccountRepository a, LedgerTransactionRepository t){accounts=a;transactions=t;}
 @Transactional
 public TransferResult transfer(String key, TransferRequest request) {
   if(key==null || key.isBlank() || key.length()>100) throw new IllegalArgumentException("A valid Idempotency-Key header is required");
   if(request.debitAccount().equals(request.creditAccount())) throw new IllegalArgumentException("Debit and credit accounts must differ");
   Optional<LedgerTransaction> prior=transactions.findByIdempotencyKey(key);
   if(prior.isPresent()) return result(prior.get(),true);
   Account debit=accounts.findById(request.debitAccount()).orElseThrow(()->new IllegalArgumentException("Debit account not found"));
   Account credit=accounts.findById(request.creditAccount()).orElseThrow(()->new IllegalArgumentException("Credit account not found"));
   BigDecimal amount=request.amount();
   debit.debit(amount); credit.credit(amount);
   try { LedgerTransaction saved=transactions.saveAndFlush(new LedgerTransaction(key,debit.getId(),credit.getId(),amount)); return result(saved,false); }
   catch(DataIntegrityViolationException race) {
     // Unique index is the final concurrency guard if two requests race on the same key.
     throw new IdempotencyConflictException("Concurrent request used the same idempotency key");
   }
 }
 private TransferResult result(LedgerTransaction tx,boolean replayed){return new TransferResult(tx.getId(),tx.getIdempotencyKey(),tx.getAmount(),replayed);}
}
