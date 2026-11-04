package dev.portfolio.ledger.api;
import dev.portfolio.ledger.service.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1")
public class LedgerController {
 private final LedgerService ledger; private final ReconciliationService reconciliation;
 public LedgerController(LedgerService l,ReconciliationService r){ledger=l;reconciliation=r;}
 @PostMapping("/transfers")
 public ResponseEntity<TransferResult> transfer(@RequestHeader("Idempotency-Key") String key,@Valid @RequestBody TransferRequest body){
   TransferResult result=ledger.transfer(key,body); return ResponseEntity.status(result.replayed()?HttpStatus.OK:HttpStatus.CREATED).body(result);
 }
}
