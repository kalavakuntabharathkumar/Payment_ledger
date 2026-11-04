package dev.portfolio.ledger.service;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.*;
@Service
public class ReconciliationService {
 public record SettlementRow(String externalReference, BigDecimal amount) {}
 public record Match(String externalReference, BigDecimal ledgerAmount, BigDecimal settlementAmount) {}
 public record Result(List<Match> matched, List<SettlementRow> unmatchedSettlement, List<String> unmatchedLedger) {}
 // Expected O(n) average time using a hash map; duplicate references are preserved as queues.
 public Result reconcile(List<SettlementRow> settlement, Map<String,BigDecimal> ledger) {
   Map<String,Deque<SettlementRow>> index=new HashMap<>();
   for(SettlementRow row:settlement) index.computeIfAbsent(row.externalReference(),k->new ArrayDeque<>()).add(row);
   List<Match> matches=new ArrayList<>(); List<SettlementRow> unmatched=new ArrayList<>();
   Set<String> matchedRefs=new HashSet<>();
   for(var entry:ledger.entrySet()){
     Deque<SettlementRow> candidates=index.get(entry.getKey());
     if(candidates==null || candidates.isEmpty()){continue;}
     SettlementRow row=candidates.removeFirst();
     if(entry.getValue().compareTo(row.amount())==0){matches.add(new Match(entry.getKey(),entry.getValue(),row.amount()));matchedRefs.add(entry.getKey());}
     else unmatched.add(row);
   }
   for(var q:index.values()) unmatched.addAll(q);
   List<String> unmatchedLedger=new ArrayList<>();
   for(String ref:ledger.keySet()) if(!matchedRefs.contains(ref)) unmatchedLedger.add(ref);
   return new Result(matches,unmatched,unmatchedLedger);
 }
}
