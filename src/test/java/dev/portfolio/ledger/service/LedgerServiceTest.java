package dev.portfolio.ledger.service;
import dev.portfolio.ledger.domain.*;
import dev.portfolio.ledger.repo.*;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.math.BigDecimal;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
class LedgerServiceTest {
 @Test void duplicateKeyReturnsPriorTransaction(){
  AccountRepository accounts=mock(AccountRepository.class); LedgerTransactionRepository txs=mock(LedgerTransactionRepository.class);
  LedgerTransaction tx=new LedgerTransaction("key","a","b",new BigDecimal("5"));
  when(txs.findByIdempotencyKey("key")).thenReturn(Optional.of(tx));
  var result=new LedgerService(accounts,txs).transfer("key",new TransferRequest("a","b",new BigDecimal("5")));
  assertTrue(result.replayed()); verifyNoInteractions(accounts);
 }
 @Test void sameAccountIsRejected(){
  var service=new LedgerService(mock(AccountRepository.class),mock(LedgerTransactionRepository.class));
  assertThrows(IllegalArgumentException.class,()->service.transfer("k",new TransferRequest("a","a",BigDecimal.ONE)));
 }
}
