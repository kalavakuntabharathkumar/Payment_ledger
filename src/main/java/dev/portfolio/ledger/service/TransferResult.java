package dev.portfolio.ledger.service;
import java.math.BigDecimal;
public record TransferResult(Long transactionId, String idempotencyKey, BigDecimal amount, boolean replayed) {}
