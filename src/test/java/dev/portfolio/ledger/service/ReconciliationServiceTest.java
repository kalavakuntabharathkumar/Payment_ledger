package dev.portfolio.ledger.service;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
class ReconciliationServiceTest {
 private final ReconciliationService service=new ReconciliationService();
 @Test void matchesInLinearPassAndReportsUnmatched(){
  var rows=List.of(new ReconciliationService.SettlementRow("a",new BigDecimal("10.00")),new ReconciliationService.SettlementRow("b",new BigDecimal("20.00")),new ReconciliationService.SettlementRow("c",new BigDecimal("7.00")));
  var ledger=Map.of("a",new BigDecimal("10.0"),"b",new BigDecimal("21.0"),"x",new BigDecimal("3"));
  var result=service.reconcile(rows,ledger);
  assertEquals(1,result.matched().size()); assertEquals(2,result.unmatchedSettlement().size()); assertTrue(result.unmatchedLedger().contains("x"));
 }
 @Test void emptyInputsAreSupported(){assertTrue(service.reconcile(List.of(),Map.of()).matched().isEmpty());}
}
